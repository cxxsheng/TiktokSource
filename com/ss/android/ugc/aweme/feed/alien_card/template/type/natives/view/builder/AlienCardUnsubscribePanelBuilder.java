package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.builder;

import Y.ACListenerS18S0200000_4;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.builder.AlienCardUnsubscribePanelBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AlienCardUnsubscribePanelBuilder {
    public static final /* synthetic */ int LJFF = 0;
    public final Aweme LIZ;
    public final String LIZIZ;
    public CharSequence LIZJ;
    public Function2<? super View, ? super DialogFragment, Unit> LIZLLL;
    public ACListenerS18S0200000_4 LJ;

    public final DuxActionSheet LIZ() {
        DuxActionSheet.Companion companion = DuxActionSheet.Companion;
        DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
        if (AlienCardLargeFontAdaption.LIZ()) {
            duxActionSheetBuilder.LJII = true;
        }
        CharSequence charSequence = this.LIZJ;
        duxActionSheetBuilder.LIZ = null;
        duxActionSheetBuilder.LIZIZ = charSequence;
        duxActionSheetBuilder.LIZJ = "保持订阅";
        duxActionSheetBuilder.addHighlightAction("取消订阅", new ALambdaS941S0100000_4(this, 39));
        ACListenerS18S0200000_4 aCListenerS18S0200000_4 = this.LJ;
        if (aCListenerS18S0200000_4 != null) {
            duxActionSheetBuilder.LJ = aCListenerS18S0200000_4;
        }
        final DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
        duxActionSheetBuild.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0taQ
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_START) {
                    onStart();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart() {
                AlienCardUnsubscribePanelBuilder alienCardUnsubscribePanelBuilder = this.a;
                Aweme aweme = alienCardUnsubscribePanelBuilder.LIZ;
                String str = alienCardUnsubscribePanelBuilder.LIZIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C1675190taM.LIZIZ(eventMapBuilderNewBuilder, aweme);
                C1675190taM.LJ(eventMapBuilderNewBuilder, aweme, str, null, null, "click_card");
                eventMapBuilderNewBuilder.appendParam("panel_Type", "cancel_subscribe_panel");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("subscribe_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "trackUnSubscribePanelShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                duxActionSheetBuild.getLifecycle().removeObserver(this);
            }
        });
        duxActionSheetBuild.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.08iV
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                AlienCardUnsubscribePanelBuilder alienCardUnsubscribePanelBuilder = this.a;
                C1675190taM.LJIILJJIL(alienCardUnsubscribePanelBuilder.LIZ, alienCardUnsubscribePanelBuilder.LIZIZ, "close");
            }
        });
        return duxActionSheetBuild;
    }

    public AlienCardUnsubscribePanelBuilder(Aweme aweme, String str) {
        this.LIZ = aweme;
        this.LIZIZ = str;
    }
}
