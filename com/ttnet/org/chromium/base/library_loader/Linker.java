package com.ttnet.org.chromium.base.library_loader;

import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.system.ErrnoException;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.base.StreamUtil;
import com.ttnet.org.chromium.base.TimeUtils;
import com.ttnet.org.chromium.base.metrics.RecordHistogram;
import java.io.IOException;

/* loaded from: classes48.dex */
public abstract class Linker {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static Linker sLinkerForAssert;
    public static Natives sNativesInstance;
    public boolean mLinkerWasWaitingSynchronously;
    public LibInfo mLocalLibInfo;
    public LibInfo mRemoteLibInfo;
    public WebViewReservationSearchResult mWebviewReservationSearchResult;
    public final Object mLock = new Object();
    public boolean mRelroProducer = true;
    public int mState = 0;

    public interface Natives {
        void findMemoryRegionAtRandomAddress(LibInfo libInfo, boolean z);

        boolean findRegionReservedByWebViewZygote(LibInfo libInfo);

        void reserveMemoryForLibrary(LibInfo libInfo);
    }

    public void atomicReplaceRelroLocked(boolean z) {
    }

    public abstract boolean keepMemoryReservationUntilLoad();

    public abstract void loadLibraryImplLocked(String str, int i);

    public void setApkFilePath(String str) {
    }

    public static class LibInfo implements Parcelable {
        public static final Parcelable.Creator<LibInfo> CREATOR = new Parcelable.Creator<LibInfo>() { // from class: com.ttnet.org.chromium.base.library_loader.Linker.LibInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LibInfo[] newArray(int i) {
                return new LibInfo[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LibInfo createFromParcel(Parcel parcel) {
                return new LibInfo(parcel);
            }
        };
        public String mLibFilePath;
        public long mLoadAddress;
        public long mLoadSize;
        public int mRelroFd;
        public long mRelroSize;
        public long mRelroStart;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }

        public LibInfo() {
            this.mRelroFd = -1;
        }

        public void close() throws IOException {
            int i = this.mRelroFd;
            if (i >= 0) {
                StreamUtil.closeQuietly(ParcelFileDescriptor.adoptFd(i));
                this.mRelroFd = -1;
            }
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("libinfo", this);
            return bundle;
        }

        public static LibInfo fromBundle(Bundle bundle) {
            bundle.setClassLoader(Linker.class.getClassLoader());
            return (LibInfo) bundle.getParcelable("libinfo");
        }

        public LibInfo(Parcel parcel) {
            this.mRelroFd = -1;
            this.mLibFilePath = parcel.readString();
            this.mLoadAddress = parcel.readLong();
            this.mLoadSize = parcel.readLong();
            this.mRelroStart = parcel.readLong();
            this.mRelroSize = parcel.readLong();
            if (parcel.readInt() != 0) {
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel);
                if (parcelFileDescriptor != null) {
                    this.mRelroFd = parcelFileDescriptor.detachFd();
                    return;
                }
                return;
            }
            this.mRelroFd = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) throws IOException {
            int i2;
            parcel.writeString(this.mLibFilePath);
            parcel.writeLong(this.mLoadAddress);
            parcel.writeLong(this.mLoadSize);
            parcel.writeLong(this.mRelroStart);
            parcel.writeLong(this.mRelroSize);
            if (this.mRelroFd >= 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            parcel.writeInt(i2);
            int i3 = this.mRelroFd;
            if (i3 >= 0) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(i3);
                    parcelFileDescriptorFromFd.writeToParcel(parcel, 0);
                    parcelFileDescriptorFromFd.close();
                } catch (IOException e) {
                    Log.e("Linker", "Can't write LibInfo file descriptor to parcel", e);
                }
            }
        }
    }

    public final void ensureInitializedImplicitlyAsLastResort() {
        ensureInitialized(true, 2, 0L);
    }

    public static Natives getLinkerJni() {
        Natives natives = sNativesInstance;
        if (natives != null) {
            return natives;
        }
        return new LinkerJni();
    }

    public void loadLinkerJniLibraryLocked() throws ErrnoException {
        LibraryLoader.setEnvForNative();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("chromium_android_linker");
    }

    public void pretendLibraryIsLoadedForTesting() {
        synchronized (this.mLock) {
            this.mState = 3;
        }
    }

    public final void waitForSharedRelrosLocked() throws InterruptedException {
        this.mLinkerWasWaitingSynchronously = true;
        while (this.mRemoteLibInfo == null) {
            try {
                this.mLock.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public Linker() {
        sLinkerForAssert = this;
    }

    private boolean shouldAtomicallyReplaceRelroAfterLoad() {
        if (this.mLinkerWasWaitingSynchronously || this.mRemoteLibInfo == null || this.mState != 3 || this.mLocalLibInfo.mLoadAddress == 0) {
            return false;
        }
        return true;
    }

    public static void setNativesForTesting(Natives natives) {
        sNativesInstance = natives;
        sLinkerForAssert = null;
    }

    public static long extractLoadAddressFromBundle(Bundle bundle) {
        return bundle.getLong("com.ttnet.org.chromium.base.android.linker.base_load_address", 0L);
    }

    public boolean isNonZeroLoadAddress(LibInfo libInfo) {
        if (libInfo != null && libInfo.mLoadAddress != 0) {
            return true;
        }
        return false;
    }

    private String preferAddressToString(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return String.valueOf(i);
                }
                return "RESERVE_RANDOM";
            }
            return "RESERVE_HINT";
        }
        return "FIND_RESERVED";
    }

    public void putLoadAddressToBundle(Bundle bundle) {
        synchronized (this.mLock) {
            LibInfo libInfo = this.mLocalLibInfo;
            if (libInfo != null) {
                long j = libInfo.mLoadAddress;
                if (j != 0) {
                    bundle.putLong("com.ttnet.org.chromium.base.android.linker.base_load_address", j);
                }
            }
        }
    }

    public void putSharedRelrosToBundle(Bundle bundle) {
        Bundle bundle2;
        synchronized (this.mLock) {
            if (this.mState == 2) {
                bundle2 = this.mLocalLibInfo.toBundle();
            } else {
                bundle2 = null;
            }
            bundle.putBundle("com.ttnet.org.chromium.base.android.linker.shared_relros", bundle2);
        }
    }

    public void recordHistograms(String str) {
        synchronized (this.mLock) {
            WebViewReservationSearchResult webViewReservationSearchResult = this.mWebviewReservationSearchResult;
            if (webViewReservationSearchResult == null) {
                return;
            }
            webViewReservationSearchResult.recordHistograms(str);
        }
    }

    public static class WebViewReservationSearchResult {
        public final long mDurationMs;
        public final boolean mSuccess;

        public void recordHistograms(String str) {
            String str2;
            if (this.mSuccess) {
                str2 = "Found";
            } else {
                str2 = "NotFound";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChromiumAndroidLinker.TimeToFindWebViewReservation.");
            sb.append(str2);
            sb.append(".");
            sb.append(str);
            RecordHistogram.recordTimesHistogram(StringBuilderCache.release(sb), this.mDurationMs);
        }

        public WebViewReservationSearchResult(boolean z, long j) {
            this.mSuccess = z;
            this.mDurationMs = j;
        }
    }

    public final void loadLibrary(String str) {
        int i;
        synchronized (this.mLock) {
            try {
                ensureInitializedImplicitlyAsLastResort();
                if (this.mRelroProducer) {
                    i = 1;
                } else {
                    i = 2;
                }
                attemptLoadLibraryLocked(str, i);
            } catch (UnsatisfiedLinkError unused) {
                Log.w("Linker", "Failed to load native library with shared RELRO, retrying without", new Object[0]);
                try {
                    this.mLocalLibInfo.mLoadAddress = 0L;
                    attemptLoadLibraryLocked(str, 0);
                } catch (UnsatisfiedLinkError e) {
                    Log.w("Linker", "Failed to load native library without RELRO sharing", new Object[0]);
                    throw e;
                }
            }
        }
    }

    public void takeSharedRelrosFromBundle(Bundle bundle) {
        LibInfo libInfoFromBundle;
        Bundle bundle2 = bundle.getBundle("com.ttnet.org.chromium.base.android.linker.shared_relros");
        if (bundle2 == null || (libInfoFromBundle = LibInfo.fromBundle(bundle2)) == null) {
            return;
        }
        synchronized (this.mLock) {
            LibInfo libInfo = this.mRemoteLibInfo;
            if (libInfo != null && libInfo.mRelroFd != -1) {
                return;
            }
            this.mRemoteLibInfo = libInfoFromBundle;
            int i = this.mState;
            if (i == 3) {
                atomicReplaceRelroLocked(false);
            } else if (i != 2) {
                this.mLock.notifyAll();
            }
        }
    }

    private void saveWebviewReservationSearchStats(boolean z, long j) {
        this.mWebviewReservationSearchResult = new WebViewReservationSearchResult(z, j);
    }

    private void attemptLoadLibraryLocked(String str, int i) {
        try {
            loadLibraryImplLocked(str, i);
            if (shouldAtomicallyReplaceRelroAfterLoad()) {
                atomicReplaceRelroLocked(true);
            }
        } finally {
            this.mLinkerWasWaitingSynchronously = false;
        }
    }

    public final void ensureInitialized(boolean z, int i, long j) {
        synchronized (this.mLock) {
            if (this.mState != 0) {
                return;
            }
            chooseAndReserveMemoryRange(z, i, j);
            this.mState = 1;
        }
    }

    private void chooseAndReserveMemoryRange(boolean z, int i, long j) throws ErrnoException {
        this.mLocalLibInfo = new LibInfo();
        this.mRelroProducer = z;
        loadLinkerJniLibraryLocked();
        boolean zKeepMemoryReservationUntilLoad = keepMemoryReservationUntilLoad();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
            }
            getLinkerJni().findMemoryRegionAtRandomAddress(this.mLocalLibInfo, zKeepMemoryReservationUntilLoad);
        }
        TimeUtils.UptimeMillisTimer uptimeMillisTimer = new TimeUtils.UptimeMillisTimer();
        boolean zFindRegionReservedByWebViewZygote = getLinkerJni().findRegionReservedByWebViewZygote(this.mLocalLibInfo);
        saveWebviewReservationSearchStats(zFindRegionReservedByWebViewZygote, uptimeMillisTimer.getElapsedMillis());
        if (zFindRegionReservedByWebViewZygote && (j == 0 || j == this.mLocalLibInfo.mLoadAddress)) {
            return;
        }
        this.mLocalLibInfo.mLoadAddress = j;
        if (j != 0) {
            if (!zKeepMemoryReservationUntilLoad) {
                return;
            }
            getLinkerJni().reserveMemoryForLibrary(this.mLocalLibInfo);
            if (this.mLocalLibInfo.mLoadAddress != 0) {
                return;
            }
        }
        getLinkerJni().findMemoryRegionAtRandomAddress(this.mLocalLibInfo, zKeepMemoryReservationUntilLoad);
    }
}
