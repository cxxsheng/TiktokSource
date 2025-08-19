package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI;
import com.ss.android.ugc.aweme.tools.infini.core.audio.player.LifecycleAwareMusicPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorMusicPanelComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public ADVEditorMusicPanelComponent$sceneActions$1$1(Object obj) {
        super(1, obj, ADVEditorMusicPanelComponent.class, "onPanelHide", "onPanelHide(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ADVEditorMusicPanelComponent aDVEditorMusicPanelComponent = (ADVEditorMusicPanelComponent) this.receiver;
        ((ADVEditorNavigationBarAPI) aDVEditorMusicPanelComponent.h.getValue(aDVEditorMusicPanelComponent, ADVEditorMusicPanelComponent.f13157t[7])).Gd(ADVEditorNavigationBarAPI.BarShowStateChangeFrom.MUSIC_QUIT, true);
        LifecycleAwareMusicPlayer lifecycleAwareMusicPlayerZ0 = aDVEditorMusicPanelComponent.z0();
        if (lifecycleAwareMusicPlayerZ0 != null) {
            lifecycleAwareMusicPlayerZ0.e = false;
            lifecycleAwareMusicPlayerZ0.LIZLLL();
            lifecycleAwareMusicPlayerZ0.LJII();
            lifecycleAwareMusicPlayerZ0.LIZIZ().LJII();
        }
        aDVEditorMusicPanelComponent.setState(AFLambdaS373S0000000_17.get$arr$(BuildConfig.VERSION_CODE));
        if (i != 1) {
            if (i == 2) {
                aDVEditorMusicPanelComponent.t0().zo0().LIZJ((ADVEditorMusicPanelComponent$onKeyDownListener$2$1) aDVEditorMusicPanelComponent.f13158m.getValue());
                return;
            }
            return;
        }
        aDVEditorMusicPanelComponent.hide();
    }
}
