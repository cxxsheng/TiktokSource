package com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music;

import X.C1AOH;
import X.C2199891Awa;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C406010FpE;
import X.C703370Rbg;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC681130Qgu;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.abtest.EditAutoLoadMusicUseRecomConfig;
import com.ss.android.ugc.aweme.port.in.ICreativeMvTemplateService;
import com.ss.android.ugc.aweme.services.upload.IServiceMusicResDownListener;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumPreMusicComponent extends LogicComponent<InterfaceC681130Qgu> implements InterfaceC681130Qgu, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final AlbumPreMusicComponent b;
    public final C1AOH c;
    public final Lazy d;
    public C406010FpE e;
    public boolean f;
    public ShortVideoContext g;
    public String h;
    public int i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC703360Rbf
    public final C703370Rbg getPreDownloadMusicData() {
        MusicModel musicModel;
        C406010FpE c406010FpE = this.e;
        String str = null;
        if (c406010FpE != null) {
            musicModel = c406010FpE.LIZ;
            str = c406010FpE.LIZIZ;
        } else {
            musicModel = null;
        }
        return new C703370Rbg(musicModel, str);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C2199891Awa c2199891AwaLJJJJJL;
        super.onDestroy();
        C1AOH c1aoh = this.c;
        if (c1aoh != null && (c2199891AwaLJJJJJL = c1aoh.LJJJJJL()) != null) {
            c2199891AwaLJJJJJL.LJ();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        Bundle extras;
        super.onCreate();
        ((Handler) this.d.getValue()).postDelayed(new Runnable() { // from class: X.0Rbt
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v0, types: [X.0Rbu] */
            @Override // java.lang.Runnable
            public final void run() {
                final AlbumPreMusicComponent albumPreMusicComponent = this.a;
                albumPreMusicComponent.getClass();
                if (!C703480Rbr.LIZ() && !EditAutoLoadMusicUseRecomConfig.getValue().getEnable()) {
                    ICreativeMvTemplateService.IMvThemeUtil iMvThemeUtilLIZJ = C2268221DjV.LIZ().LJLJL().LIZJ();
                    Activity activityLJ = C2274291DtI.LJ(albumPreMusicComponent);
                    Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    ObjectContainer objectContainer = albumPreMusicComponent.a;
                    Activity activityLJ2 = C2274291DtI.LJ(albumPreMusicComponent);
                    Intrinsics.checkNotNull(activityLJ2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    ComponentActivity componentActivity = (ComponentActivity) activityLJ2;
                    Intrinsics.checkNotNullParameter(componentActivity, "default");
                    iMvThemeUtilLIZJ.LJII((FragmentActivity) activityLJ, C0R66.LJ(objectContainer, componentActivity, true), new IServiceMusicResDownListener() { // from class: X.0Rbu
                        @Override // com.ss.android.ugc.aweme.services.upload.IServiceMusicResDownListener
                        public final void onFailed() {
                        }

                        @Override // com.ss.android.ugc.aweme.services.upload.IServiceMusicResDownListener
                        public final void onSuccess(MusicModel musicModel, String musicFile) {
                            Intrinsics.checkNotNullParameter(musicModel, "musicModel");
                            Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preDownloadMusic, musicFile:");
                            sb.append(musicFile);
                            sb.append(" musicName:");
                            sb.append(musicModel.getName());
                            ToolsLogUtil.d(c432510Gqs, "AlbumPreMusicComponent", StringBuilderCache.release(sb));
                            albumPreMusicComponent.getClass();
                            AlbumPreMusicComponent albumPreMusicComponent2 = albumPreMusicComponent;
                            albumPreMusicComponent2.e = new C406010FpE(musicModel, musicFile);
                            albumPreMusicComponent2.getClass();
                        }
                    }, albumPreMusicComponent.h, albumPreMusicComponent.i);
                }
            }
        }, 1000L);
        Intent intent = C2274291DtI.LJ(this).getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.g = (ShortVideoContext) extras.getParcelable("key_short_video_context");
            String string = extras.getString("creation_id");
            if (string == null) {
                ShortVideoContext shortVideoContext = this.g;
                if (shortVideoContext != null) {
                    string = shortVideoContext.F;
                } else {
                    string = null;
                }
            }
            this.h = string;
            this.i = extras.getInt("extra_music_panel_source");
        }
    }

    public AlbumPreMusicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        this.c = c1aohLJLJLLL instanceof C1AOH ? c1aohLJLJLLL : null;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 306));
        this.f = true;
    }
}
