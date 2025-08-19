package com.ttnet.org.chromium.base.library_loader;

import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.base.library_loader.Linker;
import java.io.IOException;

/* loaded from: classes48.dex */
public class LegacyLinker extends Linker {
    public static final /* synthetic */ boolean $assertionsDisabled = false;

    public static native boolean nativeAddZipArchivePath(String str);

    public static native boolean nativeCreateSharedRelro(String str, long j, Linker.LibInfo libInfo);

    public static native boolean nativeLoadLibrary(String str, long j, Linker.LibInfo libInfo);

    public static native boolean nativeUseSharedRelro(String str, Linker.LibInfo libInfo);

    @Override // com.ttnet.org.chromium.base.library_loader.Linker
    public boolean keepMemoryReservationUntilLoad() {
        return false;
    }

    @Override // com.ttnet.org.chromium.base.library_loader.Linker
    public void setApkFilePath(String str) {
        ensureInitializedImplicitlyAsLastResort();
        synchronized (this.mLock) {
            nativeAddZipArchivePath(str);
        }
    }

    public static void useSharedRelrosLocked(Linker.LibInfo libInfo) {
        String str = libInfo.mLibFilePath;
        if (!nativeUseSharedRelro(str, libInfo)) {
            Log.w("LegacyLinker", "Could not use shared RELRO section for %s", str);
        }
    }

    @Override // com.ttnet.org.chromium.base.library_loader.Linker
    public void loadLibraryImplLocked(String str, int i) throws InterruptedException, IOException {
        String strMapLibraryName = System.mapLibraryName(str);
        Linker.LibInfo libInfo = this.mLocalLibInfo;
        if (nativeLoadLibrary(strMapLibraryName, libInfo.mLoadAddress, libInfo)) {
            Linker.LibInfo libInfo2 = this.mLocalLibInfo;
            libInfo2.mLibFilePath = strMapLibraryName;
            if (i != 1 && i != 0) {
                waitForSharedRelrosLocked();
                useSharedRelrosLocked(this.mRemoteLibInfo);
                this.mRemoteLibInfo.close();
                this.mRemoteLibInfo = null;
                this.mState = 3;
                return;
            }
            if (!nativeCreateSharedRelro(strMapLibraryName, libInfo2.mLoadAddress, libInfo2)) {
                Log.w("LegacyLinker", "Could not create shared RELRO for %s at %x", strMapLibraryName, Long.valueOf(this.mLocalLibInfo.mLoadAddress));
                this.mLocalLibInfo.mRelroFd = -1;
            }
            useSharedRelrosLocked(this.mLocalLibInfo);
            this.mState = 2;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unable to load library: ");
        sb.append(strMapLibraryName);
        String strRelease = StringBuilderCache.release(sb);
        Log.e("LegacyLinker", strRelease, new Object[0]);
        throw new UnsatisfiedLinkError(strRelease);
    }
}
