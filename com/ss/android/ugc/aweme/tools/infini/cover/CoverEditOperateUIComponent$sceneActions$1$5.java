package com.ss.android.ugc.aweme.tools.infini.cover;

import X.C2274291DtI;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverEditOperateUIComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function0<Unit> {
    public CoverEditOperateUIComponent$sceneActions$1$5(Object obj) {
        super(0, obj, CoverEditOperateUIComponent.class, "coverGuide", "coverGuide()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        CoverEditOperateUIComponent coverEditOperateUIComponent = (CoverEditOperateUIComponent) this.receiver;
        coverEditOperateUIComponent.getClass();
        SmartRouter.buildRoute(C2274291DtI.LJ(coverEditOperateUIComponent), "https://api.amemv.com/magic/eco/runtime/release/665979fba96f6605eae43303?should_full_screen=1&hide_nav_bar=1&auto_play_bgm=1&container_bg_color=%23f3faff&loading_bg_color=%23f3faff&loading_duration=1000&awe_falcon=sh&_pia_=1&loader_name=forest&appType=douyin&magic_page_no=1&magic_source=mp_default").open();
        NoteMobUtils.LJJJJJL(coverEditOperateUIComponent.getCreationData());
    }
}
