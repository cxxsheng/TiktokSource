package com.ss.android.ugc.aweme.music.biz;

import X.C14IP;
import X.C14IU;
import X.C1DQ2;
import X.C1DQ8;
import X.C1DQA;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.ab.MusicPlayerRefactor;
import com.ss.android.ugc.aweme.music.core.player.AsyncTTMusicPlayer;
import com.ss.android.ugc.aweme.music.core.player.UniMusicPlayerBizScene;
import com.ss.android.ugc.aweme.music.expect.IMusicProviderConfig;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.utils.MusicBaseUtil;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S0110000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public class MusicPlayerV2 {
    public final Context LIZ;
    public final String LIZIZ;
    public C1DQ2 LIZJ;
    public C1DQ8 LIZLLL;

    public void LJIIIZ() {
    }

    public C1DQ8 LIZIZ() {
        return this.LIZLLL;
    }

    public final void LJ() {
        C1DQ2 c1dq2 = this.LIZJ;
        if (c1dq2 != null) {
            c1dq2.pause();
        }
    }

    public final int LIZ() {
        C1DQ2 c1dq2 = this.LIZJ;
        if (c1dq2 != null) {
            return c1dq2.LJFF();
        }
        return 0;
    }

    public final void LJII() {
        C1DQ2 c1dq2 = this.LIZJ;
        if (c1dq2 != null) {
            c1dq2.release();
        }
        this.LIZJ = null;
    }

    public final void LIZLLL() {
        C1DQ2 asyncTTMusicPlayer;
        if (this.LIZJ != null) {
            return;
        }
        String bizScene = this.LIZIZ;
        Intrinsics.checkNotNullParameter(bizScene, "bizScene");
        if (MusicPlayerRefactor.LIZ(bizScene)) {
            asyncTTMusicPlayer = new UniMusicPlayerBizScene(bizScene);
        } else {
            asyncTTMusicPlayer = new AsyncTTMusicPlayer("");
        }
        this.LIZJ = asyncTTMusicPlayer;
        asyncTTMusicPlayer.LJII(new C14IU() { // from class: X.1DQ7
            @Override // X.C14IU
            public final void LJJIFFI() {
                C1DQ8 c1dq8LIZIZ = this.LIZ.LIZIZ();
                if (c1dq8LIZIZ != null) {
                    c1dq8LIZIZ.LJJIFFI();
                }
            }

            @Override // X.C14IU
            public final void LJJII() {
                C1DQ8 c1dq8LIZIZ = this.LIZ.LIZIZ();
                if (c1dq8LIZIZ != null) {
                    c1dq8LIZIZ.LJJII();
                }
            }

            @Override // X.C14IU
            public final void onPlayCompleted() {
                C1DQ8 c1dq8LIZIZ = this.LIZ.LIZIZ();
                if (c1dq8LIZIZ != null) {
                    c1dq8LIZIZ.onPlayCompleted();
                }
            }

            @Override // X.C14IU
            public final void onPrepared() {
                C1DQ8 c1dq8LIZIZ = this.LIZ.LIZIZ();
                if (c1dq8LIZIZ != null) {
                    c1dq8LIZIZ.onPrepared();
                }
            }

            @Override // X.C14IU
            public final void LJJIL(int i) {
                C1DQ8 c1dq8LIZIZ = this.LIZ.LIZIZ();
                if (c1dq8LIZIZ != null) {
                    c1dq8LIZIZ.LJ();
                }
            }

            @Override // X.C14IU
            public final void LJJIJLIJ(float f, int i) {
                C1DQ8 c1dq8LIZIZ = this.LIZ.LIZIZ();
                if (c1dq8LIZIZ != null) {
                    c1dq8LIZIZ.LJJIJLIJ(f, i);
                }
            }

            @Override // X.C14IU
            public final void LJJIZ(int i, Object obj) {
                C1DQ8 c1dq8LIZIZ = this.LIZ.LIZIZ();
                if (c1dq8LIZIZ != null) {
                    c1dq8LIZIZ.onFailed(i, String.valueOf(0));
                }
            }
        });
    }

    public void LJIIIIZZ(C1DQ8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = listener;
    }

    public final void LJFF(MusicBuzModel buzModel) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        LIZJ(buzModel, new ALambdaS112S0110000_48(this, false, 8));
    }

    public MusicPlayerV2(Context context, String bizScene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizScene, "bizScene");
        this.LIZ = context;
        this.LIZIZ = bizScene;
    }

    public final void LIZJ(MusicBuzModel musicBuzModel, Function1<? super C14IP, Unit> function1) {
        String urlKey;
        String strLIZJ;
        String str;
        List<String> urlList;
        if (musicBuzModel.isOnlineMusic() && !NetworkUtils.isNetworkAvailable(this.LIZ)) {
            C1DQ8 c1dq8LIZIZ = LIZIZ();
            if (c1dq8LIZIZ != null) {
                c1dq8LIZIZ.onFailed(524289, "isNetworkAvailable");
                return;
            }
            return;
        }
        Lazy lazy = MusicBaseUtil.LIZ;
        if (!MusicBaseUtil.LIZ(musicBuzModel, this.LIZ, true, false)) {
            C1DQ8 c1dq8LIZIZ2 = LIZIZ();
            if (c1dq8LIZIZ2 != null) {
                c1dq8LIZIZ2.onFailed(524290, "checkValidMusic");
                return;
            }
            return;
        }
        String urlKey2 = null;
        List<String> urlList2 = null;
        if (musicBuzModel.isOnlineMusic()) {
            C1DQA.LIZIZ(musicBuzModel);
            String localPath = musicBuzModel.getLocalPath();
            C14IP c14ip = new C14IP();
            c14ip.LJII = musicBuzModel.getMusic().getMid();
            UrlModel playUrl = musicBuzModel.getMusic().getPlayUrl();
            if (playUrl != null) {
                urlKey = playUrl.getUrlKey();
            } else {
                urlKey = null;
            }
            c14ip.LJIIIIZZ = urlKey;
            IMusicProviderConfig iMusicProviderConfig = (IMusicProviderConfig) ServiceManagerExt.getOrNull(IMusicProviderConfig.class);
            if (iMusicProviderConfig != null) {
                strLIZJ = iMusicProviderConfig.LIZJ(localPath);
            } else {
                strLIZJ = null;
            }
            c14ip.LJFF = musicBuzModel.getRealAuditionDuration();
            if (!TextUtils.isEmpty(strLIZJ) && !TextUtils.isEmpty(strLIZJ) && FileUtils.LIZJ(strLIZJ) && FileUtils.LJIIJ(strLIZJ) > 0 && localPath != null && !StringsKt__StringsJVMKt.startsWith$default(localPath, "http", false, 2, null)) {
                c14ip.LIZ = strLIZJ;
                function1.invoke(c14ip);
                C1DQ8 c1dq8LIZIZ3 = LIZIZ();
                if (c1dq8LIZIZ3 != null) {
                    c1dq8LIZIZ3.LJL();
                    return;
                }
                return;
            }
            if (musicBuzModel.getMusic().isNeedSetCookie()) {
                UrlModel playUrl2 = musicBuzModel.getMusic().getPlayUrl();
                if (playUrl2 == null || (urlList = playUrl2.getUrlList()) == null || (str = urlList.get(0)) == null) {
                    str = "";
                }
                String cookie = CookieManager.getInstance().getCookie(str);
                HashMap<String, String> map = new HashMap<>();
                map.put("cookie", cookie);
                c14ip.LJI = map;
            }
            UrlModel playUrl3 = musicBuzModel.getMusic().getPlayUrl();
            if (playUrl3 != null) {
                urlList2 = playUrl3.getUrlList();
            }
            c14ip.LIZIZ = urlList2;
            function1.invoke(c14ip);
            C1DQ8 c1dq8LIZIZ4 = LIZIZ();
            if (c1dq8LIZIZ4 != null) {
                c1dq8LIZIZ4.LJL();
                return;
            }
            return;
        }
        C1DQA.LIZIZ(musicBuzModel);
        String localPath2 = musicBuzModel.getLocalPath();
        C14IP c14ip2 = new C14IP();
        UrlModel playUrl4 = musicBuzModel.getMusic().getPlayUrl();
        if (playUrl4 != null) {
            urlKey2 = playUrl4.getUrlKey();
        }
        c14ip2.LJIIIIZZ = urlKey2;
        c14ip2.LJII = musicBuzModel.getMusic().getMid();
        c14ip2.LJFF = musicBuzModel.getRealAuditionDuration();
        if (!TextUtils.isEmpty(localPath2) && !TextUtils.isEmpty(localPath2) && FileUtils.LIZJ(localPath2) && FileUtils.LJIIJ(localPath2) > 0) {
            c14ip2.LIZ = localPath2;
            c14ip2.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
            function1.invoke(c14ip2);
            C1DQ8 c1dq8LIZIZ5 = LIZIZ();
            if (c1dq8LIZIZ5 != null) {
                c1dq8LIZIZ5.LJL();
                return;
            }
            return;
        }
        C1DQ8 c1dq8LIZIZ6 = LIZIZ();
        if (c1dq8LIZIZ6 != null) {
            c1dq8LIZIZ6.onFailed(524289, "isNetworkAvailable");
        }
    }

    public final void LJI(MusicBuzModel buzModel, final int i, final int i2, final boolean z) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        LIZJ(buzModel, new Function1<C14IP, Unit>() { // from class: com.ss.android.ugc.aweme.music.biz.MusicPlayerV2$play$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C14IP c14ip) {
                C14IP it = c14ip;
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.LIZLLL();
                C1DQ2 c1dq2 = this.this$0.LIZJ;
                if (c1dq2 != null) {
                    c1dq2.LJIIJ(i, i2, it, z);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
