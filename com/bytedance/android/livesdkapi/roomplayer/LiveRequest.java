package com.bytedance.android.livesdkapi.roomplayer;

import X.C0ZWF;
import X.C14H2;
import X.C436960Gy3;
import X.C902420ZLp;
import X.C904920ZVf;
import X.C905330ZWu;
import X.C906120ZZv;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.model.LiveStreamType;
import com.bytedance.android.livesdkapi.model.P2PSuggestInfo;
import com.bytedance.android.livesdkapi.model.SharpenParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveRequest {
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public LiveStreamType LIZLLL;
    public final String LJ;
    public final String LJFF;
    public boolean LJI;
    public final boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final boolean LJIIJ;
    public final float LJIIJJI;
    public final long LJIIL;
    public boolean LJIILIIL = false;
    public int LJIILJJIL;
    public final boolean LJIILL;
    public final C436960Gy3 LJIILLIIL;
    public final String LJIIZILJ;
    public final MutableLiveData<Boolean> LJIJ;
    public final MutableLiveData<Boolean> LJIJI;
    public boolean LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public C0ZWF LJJ;
    public int LJJI;
    public int LJJIFFI;
    public C902420ZLp LJJII;
    public VideoEffectInitConfigBuilder LJJIII;
    public boolean LJJIIJ;
    public boolean LJJIIJZLJL;
    public JSONObject LJJIIZ;
    public C904920ZVf LJJIIZI;
    public int LJJIJ;
    public int LJJIJIIJI;
    public final long LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;
    public SharpenParams LJJIL;
    public P2PSuggestInfo LJJIZ;
    public C905330ZWu LJJJ;
    public C906120ZZv LJJJI;
    public String LJJJIL;

    public static final class Builder {
        public boolean LJI;
        public boolean LJIIIIZZ;
        public boolean LJIIIZ;
        public boolean LJIIJ;
        public boolean LJIIL;
        public int LJIILJJIL;
        public boolean LJIILL;
        public JSONObject LJIILLIIL;
        public boolean LJIJJ;
        public float[] LJIL;
        public float[] LJJ;
        public float[] LJJI;
        public String LIZ = "";
        public String LIZIZ = "";
        public String LIZJ = "";
        public LiveStreamType LIZLLL = LiveStreamType.VIDEO;
        public String LJ = "";
        public String LJFF = "";
        public boolean LJII = true;
        public float LJIIJJI = 16.0f;
        public long LJIILIIL = -1;
        public int LJIIZILJ = -1;
        public int LJIJ = -1;
        public int LJIJI = -1;
        public int LJIJJLI = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        public String LJJIFFI = "";

        public final LiveRequest build() {
            LiveRequest liveRequest = new LiveRequest(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIILIIL, this.LJIILJJIL, this.LJIIL, new C436960Gy3(this.LJIJJ, this.LJIIZILJ, this.LJIJ, this.LJIJI, this.LJIL, this.LJJ, this.LJJI, this.LJIJJLI), this.LJJIFFI);
            liveRequest.LJJIIJZLJL = this.LJIILL;
            liveRequest.LJJIIZ = this.LJIILLIIL;
            return liveRequest;
        }

        public final Builder mute(boolean z) {
            this.LJIIIZ = z;
            return this;
        }

        public final void LIZ(String enterLiveSource) {
            Intrinsics.checkNotNullParameter(enterLiveSource, "enterLiveSource");
            this.LJ = enterLiveSource;
        }

        public final void LIZIZ(String resolution) {
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            this.LIZIZ = resolution;
        }

        public final void LIZJ(LiveStreamType streamType) {
            Intrinsics.checkNotNullParameter(streamType, "streamType");
            this.LIZLLL = streamType;
        }

        public final Builder streamData(String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.LIZ = data;
            return this;
        }
    }

    public static String LIZ(String str, Function1 function1) {
        try {
            JSONObject jSONObjectOptJSONObject = ((JSONObject) function1.invoke(str)).optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.roo6.liv299", "gdfstr1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final boolean LIZIZ(LiveRequest liveRequest, Function1<? super String, ? extends JSONObject> getStreamDataObject) {
        String host;
        String path;
        String host2;
        Intrinsics.checkNotNullParameter(liveRequest, "liveRequest");
        Intrinsics.checkNotNullParameter(getStreamDataObject, "getStreamDataObject");
        boolean zLIZ = true;
        if (!StringsKt__StringsKt.isBlank(this.LIZ)) {
            if (Intrinsics.areEqual(this.LIZ, liveRequest.LIZ) || Intrinsics.areEqual(LIZ(this.LIZ, getStreamDataObject), LIZ(liveRequest.LIZ, getStreamDataObject))) {
                return true;
            }
            return false;
        }
        try {
            Uri uri = Uri.parse(this.LJIJJLI);
            Uri uri2 = Uri.parse(liveRequest.LJIJJLI);
            StringBuilder sb = StringBuilderCache.get();
            String path2 = null;
            if (uri != null) {
                host = uri.getHost();
            } else {
                host = null;
            }
            sb.append(host);
            if (uri == null) {
                path = null;
            } else {
                path = uri.getPath();
            }
            sb.append(path);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            if (uri2 != null) {
                host2 = uri2.getHost();
            } else {
                host2 = null;
            }
            sb2.append(host2);
            if (uri2 != null) {
                path2 = uri2.getPath();
            }
            sb2.append(path2);
            zLIZ = C14H2.LIZ(strRelease, StringBuilderCache.release(sb2));
            return zLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.roo6.liv299", "issamstr1", "java/lang/Exception", ProfileManager.VERSION);
            return zLIZ;
        }
    }

    public LiveRequest(String str, String str2, String str3, LiveStreamType liveStreamType, String str4, String str5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f, long j, int i, boolean z6, C436960Gy3 c436960Gy3, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = liveStreamType;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = z4;
        this.LJIIJ = z5;
        this.LJIIJJI = f;
        this.LJIIL = j;
        this.LJIILJJIL = i;
        this.LJIILL = z6;
        this.LJIILLIIL = c436960Gy3;
        this.LJIIZILJ = str6;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(Boolean.TRUE);
        this.LJIJ = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(Boolean.FALSE);
        this.LJIJI = mutableLiveData2;
        this.LJJIJIIJI = -1;
        this.LJJIJIIJIL = -1L;
        this.LJJJIL = GeckoXAdapter.INVALID_BUCKET_ID;
    }
}
