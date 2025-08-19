package com.ss.android.ugc.aweme.favorites.viewholder;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CollectListMixHeader {
    public static final /* synthetic */ int LIZLLL = 0;
    public final View LIZ;
    public final String LIZIZ;
    public final ArrayList<Function0<Unit>> LIZJ;

    /* renamed from: com.ss.android.ugc.aweme.favorites.viewholder.CollectListMixHeader$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, CollectListMixHeader.class, "eventTipCancel", "eventTipCancel()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CollectListMixHeader collectListMixHeader = (CollectListMixHeader) this.receiver;
            collectListMixHeader.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", collectListMixHeader.LIZIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_fav_hint_cancel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.CollectListMixHeader", "com.ss.android.ugc.aweme.favorites.viewholder.CollectListMixHeader", "eventTipCancel", "()V", "0");
        }
    }

    public static final class Companion {
        public static void LIZ(ViewStub view, String enterFrom) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Keva repo = Keva.getRepo("favorite_mix_tip_dismiss");
            if (repo.getBoolean("show_header_tip", true)) {
                View viewInflate = view.inflate();
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                CollectListMixHeader collectListMixHeader = new CollectListMixHeader(viewInflate, enterFrom);
                collectListMixHeader.LIZJ.add(new ALambdaS833S0100000_2(repo, 226));
            }
        }
    }

    public CollectListMixHeader(View headerView, String enterFrom) {
        Intrinsics.checkNotNullParameter(headerView, "headerView");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = headerView;
        this.LIZIZ = enterFrom;
        ArrayList<Function0<Unit>> arrayList = new ArrayList<>();
        this.LIZJ = arrayList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(headerView, R.id.xw4);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2030));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_fav_hint_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.CollectListMixHeader", "com.ss.android.ugc.aweme.favorites.viewholder.CollectListMixHeader", "eventTipShow", "()V", "0");
        arrayList.add(new AnonymousClass2(this));
    }
}
