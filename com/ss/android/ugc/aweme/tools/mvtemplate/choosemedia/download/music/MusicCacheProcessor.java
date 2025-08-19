package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.download.music;

import X.AbstractC708340Rjh;
import X.C0RXD;
import X.C1395270mIs;
import X.C406010FpE;
import X.C703370Rbg;
import X.C708160RjP;
import X.C708410Rjo;
import X.InterfaceC2259851DQm;
import X.InterfaceC708230RjW;
import X.InterfaceC708530Rk0;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MusicCacheProcessor extends AbstractC708340Rjh {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicCacheProcessor(C708410Rjo data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC708230RjW
    public final void LIZ(Object obj) {
        String strLIZIZ;
        Activity activity;
        C703370Rbg preDownloadMusicData;
        String name;
        Pair<? extends MusicModel, String> pair;
        String strLIZIZ2;
        String urlKey;
        String urlKey2;
        UrlModel url;
        this.LIZJ.LIZIZ();
        C708410Rjo c708410Rjo = this.LIZ;
        C708160RjP c708160RjP = c708410Rjo.LIZ;
        if (c708160RjP != null) {
            c708160RjP.LJIIJ = 4;
        }
        boolean z = c708410Rjo.LJIIZILJ;
        String strLIZIZ3 = null;
        if (z) {
            InterfaceC708230RjW interfaceC708230RjW = this.LIZIZ;
            if (interfaceC708230RjW != null) {
                interfaceC708230RjW.LIZ(null);
                return;
            }
            return;
        }
        InterfaceC2259851DQm interfaceC2259851DQmLJ = MusicExternalServiceImpl.LJIIJJI().LJ();
        if (interfaceC2259851DQmLJ != null) {
            C708410Rjo c708410Rjo2 = this.LIZ;
            String str = c708410Rjo2.LJIIIIZZ;
            MusicModel musicModel = c708410Rjo2.LJIIL;
            if (musicModel != null && (url = musicModel.getUrl()) != null) {
                urlKey2 = url.getUrlKey();
            } else {
                urlKey2 = null;
            }
            strLIZIZ = interfaceC2259851DQmLJ.LIZIZ(str, urlKey2);
        } else {
            strLIZIZ = null;
        }
        C708410Rjo c708410Rjo3 = this.LIZ;
        if (c708410Rjo3.LJIIIZ != null && !TextUtils.isEmpty(c708410Rjo3.LJIIIIZZ) && StringExtKt.isNotNullOrEmpty(strLIZIZ)) {
            long jLIZ = this.LIZJ.LIZ("use shoot same music cache", "success");
            C708410Rjo c708410Rjo4 = this.LIZ;
            C708160RjP c708160RjP2 = c708410Rjo4.LIZ;
            if (c708160RjP2 != null) {
                c708160RjP2.LJFF = (int) jLIZ;
            }
            c708410Rjo4.LJIIIIZZ = strLIZIZ;
            InterfaceC708530Rk0 interfaceC708530Rk0 = c708410Rjo4.LIZLLL;
            MusicModel musicModel2 = c708410Rjo4.LJIIIZ;
            Intrinsics.checkNotNull(musicModel2);
            String str2 = this.LIZ.LJIIIIZZ;
            Intrinsics.checkNotNull(str2);
            LIZIZ(interfaceC708530Rk0, musicModel2, str2, true);
            return;
        }
        if (!TextUtils.isEmpty(this.LIZ.LJIJI)) {
            InterfaceC708230RjW interfaceC708230RjW2 = this.LIZIZ;
            if (interfaceC708230RjW2 != null) {
                interfaceC708230RjW2.LIZ(null);
                return;
            }
            return;
        }
        if (this.LIZ.LJIILLIIL && (pair = C0RXD.LIZ) != null) {
            InterfaceC2259851DQm interfaceC2259851DQmLJ2 = IMusicExternalServiceKt.LIZ().LJ();
            if (interfaceC2259851DQmLJ2 != null) {
                String second = pair.getSecond();
                UrlModel url2 = pair.getFirst().getUrl();
                if (url2 != null) {
                    urlKey = url2.getUrlKey();
                } else {
                    urlKey = null;
                }
                strLIZIZ2 = interfaceC2259851DQmLJ2.LIZIZ(second, urlKey);
            } else {
                strLIZIZ2 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(strLIZIZ2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("use LastRecommendMusic :");
                sb.append(pair.getFirst().getName());
                StringBuilderCache.release(sb);
                InterfaceC708530Rk0 interfaceC708530Rk02 = this.LIZ.LIZLLL;
                MusicModel first = pair.getFirst();
                InterfaceC2259851DQm interfaceC2259851DQmLJ3 = MusicExternalServiceImpl.LJIIJJI().LJ();
                if (interfaceC2259851DQmLJ3 != null) {
                    String second2 = pair.getSecond();
                    UrlModel url3 = pair.getFirst().getUrl();
                    if (url3 != null) {
                        strLIZIZ3 = url3.getUrlKey();
                    }
                    strLIZIZ3 = interfaceC2259851DQmLJ3.LIZIZ(second2, strLIZIZ3);
                }
                LIZIZ(interfaceC708530Rk02, first, String.valueOf(strLIZIZ3), false);
                return;
            }
        }
        WeakReference<Activity> weakReference = this.LIZ.LIZIZ;
        if (weakReference != null && (activity = weakReference.get()) != null && (activity instanceof FragmentActivity)) {
            AlbumPreMusicComponent albumPreMusicComponent = this.LIZ.LJIJ;
            if (albumPreMusicComponent != null && (preDownloadMusicData = albumPreMusicComponent.getPreDownloadMusicData()) != null && preDownloadMusicData.LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("use preDownloadMusic :");
                MusicModel musicModel3 = preDownloadMusicData.LIZ;
                if (musicModel3 != null) {
                    name = musicModel3.getName();
                } else {
                    name = null;
                }
                sb2.append(name);
                StringBuilderCache.release(sb2);
                albumPreMusicComponent.getClass();
                albumPreMusicComponent.e = new C406010FpE(null, null);
                long jLIZ2 = this.LIZJ.LIZ("use music cache", "success");
                C708410Rjo c708410Rjo5 = this.LIZ;
                C708160RjP c708160RjP3 = c708410Rjo5.LIZ;
                if (c708160RjP3 != null) {
                    c708160RjP3.LJFF = (int) jLIZ2;
                }
                InterfaceC708530Rk0 interfaceC708530Rk03 = c708410Rjo5.LIZLLL;
                MusicModel musicModel4 = preDownloadMusicData.LIZ;
                Intrinsics.checkNotNull(musicModel4);
                String str3 = preDownloadMusicData.LIZIZ;
                Intrinsics.checkNotNull(str3);
                LIZIZ(interfaceC708530Rk03, musicModel4, str3, false);
                return;
            }
            List<String> list = this.LIZ.LJ;
            if (list != null && list.size() > 1) {
                long jLIZ3 = this.LIZJ.LIZ("use music download after go image edit page", "failed.");
                C708160RjP c708160RjP4 = this.LIZ.LIZ;
                if (c708160RjP4 != null) {
                    c708160RjP4.LJFF = (int) jLIZ3;
                }
                C1395270mIs.LIZJ(0L, new ALambdaS847S0100000_16(this, 1093));
                return;
            }
        }
        C708410Rjo c708410Rjo6 = this.LIZ;
        if (c708410Rjo6.LJIILL) {
            InterfaceC708530Rk0 interfaceC708530Rk04 = c708410Rjo6.LIZLLL;
            MusicModel musicModel5 = new MusicModel();
            musicModel5.setId(Long.MIN_VALUE);
            LIZIZ(interfaceC708530Rk04, musicModel5, "", false);
            return;
        }
        InterfaceC708230RjW interfaceC708230RjW3 = this.LIZIZ;
        if (interfaceC708230RjW3 != null) {
            interfaceC708230RjW3.LIZ(null);
        }
    }

    public static void LIZIZ(final InterfaceC708530Rk0 interfaceC708530Rk0, final MusicModel musicModel, final String str, final boolean z) {
        C1395270mIs.LIZJ(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.download.music.MusicCacheProcessor$postOnSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC708530Rk0 interfaceC708530Rk02 = interfaceC708530Rk0;
                if (interfaceC708530Rk02 != null) {
                    interfaceC708530Rk02.LIZ(musicModel, str, z);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
