package com.ss.android.ugc.aweme.extension.group;

import X.C0WDC;
import X.C1061603yl;
import X.C16YN;
import X.C16YO;
import X.C16YQ;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.extension.group.GroupExtensionDialog;
import com.ss.android.ugc.aweme.extension.group.GroupPublishExtension;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.ExtensionState;
import com.ss.android.ugc.aweme.services.publish.GroupPublishModel;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PublishExtensionController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class GroupPublishExtension implements IAVPublishExtension<GroupPublishModel>, IGroupPublishExtension, LifecycleOwner, GroupPublishModel.OnExtensionStateChangedListener {
    public final GroupPublishModel a;
    public final ArrayList<C16YO<?>> b;
    public GroupExtensionDialog c;
    public PublishExtensionController d;
    public C1061603yl e;
    public AVPublishExtensionComponent f;
    public final C16YQ g;
    public String h;
    public boolean i;
    public final C16YN j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "group_publish_extension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreateFinish() {
        IAVPublishExtension.DefaultImpls.onCreateFinish(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final GroupPublishModel provideExtensionData() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return (Lifecycle) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void hide() {
        C1061603yl c1061603yl = this.e;
        if (c1061603yl != null) {
            c1061603yl.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onResume() {
        LIZ(AFLambdaS375S0000000_18.get$arr$(18));
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
        LIZ(AFLambdaS375S0000000_18.get$arr$(17));
        this.a.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void show() {
        C1061603yl c1061603yl = this.e;
        if (c1061603yl != null) {
            c1061603yl.setVisibility(0);
        }
        C16YQ c16yq = this.g;
        ArrayList<C16YO<?>> extensions = this.b;
        c16yq.getClass();
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        final List<Integer> listLIZ = C16YQ.LIZ(extensions);
        if (!Intrinsics.areEqual(c16yq.LIZ, listLIZ) && !c16yq.LIZIZ) {
            c16yq.LIZ = listLIZ;
            c16yq.LIZIZ = true;
            CreativeMonitorExperiment.LJII("common_task_binding_button_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.extension.group.GroupPublishViewModel$logExtensionShowEvent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("task_type", listLIZ);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension
    public final void setDialogTitle(String str) {
        this.h = str;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        LIZ(new ALambdaS902S0100000_18(publishOutput, 45));
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        LIZ(new ALambdaS902S0100000_18(publishOutput, 46));
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        LIZ(new ALambdaS902S0100000_18(outState, 47));
    }

    public final void LIZ(Function1 function1) {
        Iterator<C16YO<?>> it = this.b.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next().LIZIZ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.16YN] */
    public GroupPublishExtension(GroupPublishModel stateModel) {
        Intrinsics.checkNotNullParameter(stateModel, "stateModel");
        this.a = stateModel;
        this.b = new ArrayList<>();
        this.g = new C16YQ();
        this.h = "";
        this.i = true;
        this.j = new PublishExtensionController.ActionListener() { // from class: X.16YN
            @Override // com.ss.android.ugc.aweme.utils.PublishExtensionController.ActionListener
            public final void LIZ(View view, PublishExtensionController.ActionListener.ActionType action, boolean z) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(action, "action");
                if (!z) {
                    return;
                }
                GroupExtensionDialog groupExtensionDialog = this.LIZ.c;
                if (groupExtensionDialog != null) {
                    if (groupExtensionDialog.isShowing()) {
                        return;
                    } else {
                        groupExtensionDialog.dismiss();
                    }
                }
                GroupPublishExtension groupPublishExtension = this.LIZ;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ArrayList<C16YO<?>> arrayList = groupPublishExtension.b;
                ArrayList arrayList2 = new ArrayList();
                Iterator<C16YO<?>> it = arrayList.iterator();
                while (it.hasNext()) {
                    C16YO<?> next = it.next();
                    if (next.LIZLLL.isAvailable()) {
                        arrayList2.add(next);
                    }
                }
                GroupExtensionDialog groupExtensionDialog2 = new GroupExtensionDialog(context, arrayList2, groupPublishExtension.h);
                groupPublishExtension.c = groupExtensionDialog2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(groupExtensionDialog2);
                GroupPublishExtension groupPublishExtension2 = this.LIZ;
                C16YQ c16yq = groupPublishExtension2.g;
                ArrayList<C16YO<?>> extensions = groupPublishExtension2.b;
                c16yq.getClass();
                Intrinsics.checkNotNullParameter(extensions, "extensions");
                CreativeMonitorExperiment.LJII("common_task_binding_button_click", new ALambdaS515S0200000_42(c16yq, (C16YQ) extensions, (List<? extends C16YO<?>>) 46));
            }
        };
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 177));
    }

    @Override // com.ss.android.ugc.aweme.services.publish.GroupPublishModel.OnExtensionStateChangedListener
    public final void onStateChanged(ExtensionState newState) {
        String name;
        IAVPublishExtension<?> iAVPublishExtension;
        Intrinsics.checkNotNullParameter(newState, "newState");
        Iterator<C16YO<?>> it = this.b.iterator();
        C16YO<?> c16yo = null;
        C16YO<?> c16yo2 = null;
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            C16YO<?> next = it.next();
            if (Intrinsics.areEqual(newState.getIdentity(), next.LIZ)) {
                ExtensionState extensionStateCopy = newState.copy(newState.identity, newState.isAvailable, newState.isSelected, newState.isEnable);
                Intrinsics.checkNotNullParameter(extensionStateCopy, "<set-?>");
                next.LIZLLL = extensionStateCopy;
            }
            ExtensionState extensionState = next.LIZLLL;
            if (extensionState.isSelected() && extensionState.isAvailable()) {
                c16yo2 = next;
            }
            if (extensionState.isAvailable()) {
                i++;
            }
            if (next.LJ) {
                i2++;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGroupExtension, selected:");
        if (c16yo2 != null && (iAVPublishExtension = c16yo2.LIZIZ) != null) {
            name = iAVPublishExtension.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(", enableCount:");
        sb.append(i);
        sb.append(",preparedCount:");
        sb.append(i2);
        Logger.d("group_publish_extension", StringBuilderCache.release(sb));
        if (this.i && i2 < this.b.size()) {
            return;
        }
        if (c16yo2 != null) {
            PublishExtensionController publishExtensionController = this.d;
            if (publishExtensionController != null) {
                publishExtensionController.LIZIZ(false);
            }
            show();
        } else if (i == 1) {
            Iterator<C16YO<?>> it2 = this.b.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C16YO<?> next2 = it2.next();
                if (next2.LIZLLL.isAvailable()) {
                    c16yo = next2;
                    break;
                }
            }
            PublishExtensionController publishExtensionController2 = this.d;
            if (publishExtensionController2 != null) {
                publishExtensionController2.LIZIZ(false);
            }
            show();
            c16yo2 = c16yo;
        } else if (i > 1) {
            PublishExtensionController publishExtensionController3 = this.d;
            if (publishExtensionController3 != null) {
                publishExtensionController3.LIZIZ(true);
            }
            show();
        } else {
            hide();
        }
        Iterator<C16YO<?>> it3 = this.b.iterator();
        while (it3.hasNext()) {
            C16YO<?> next3 = it3.next();
            boolean zAreEqual = Intrinsics.areEqual(next3, c16yo2);
            IAVPublishExtension<?> iAVPublishExtension2 = next3.LIZIZ;
            if (iAVPublishExtension2 instanceof IGroupPublishExtension.SubExtension) {
                ((IGroupPublishExtension.SubExtension) iAVPublishExtension2).updateViewState(next3.LIZLLL, zAreEqual);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension
    public final <E> void registerExtension(Class<E> clazz, IAVPublishExtension<E> extension) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(extension, "extension");
        if (extension instanceof IGroupPublishExtension.SubExtension) {
            this.b.add(new C16YO<>(this, clazz, extension, this));
            return;
        }
        throw new IllegalStateException("extension should implements IGroupPublishExtension.SubExtension");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.03yl, android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, final IAVPublishExtension.Callback callback) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        EventBusWrapper.register(this);
        this.f = component;
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        if (extensionWidgetContainer == 0) {
            return;
        }
        extensionMisc.getExtensionDataRepo();
        final Context context = extensionWidgetContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ?? r2 = new LinearLayout(context) { // from class: X.03yl
            public final FrameLayout a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                FrameLayout frameLayout = new FrameLayout(context, null, 0);
                this.a = frameLayout;
                super.addView(frameLayout, -1, new LinearLayout.LayoutParams(-1, -1));
            }

            @Override // android.view.ViewGroup
            public final void addView(View view) {
                this.a.addView(view);
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext1.gr.GroupPublishExtension$GroupLinearLayout", "com_ss_android_ugc_aweme_extension_group_GroupPublishExtension$GroupLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.ViewGroup, android.view.ViewManager
            public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
                this.a.addView(view, layoutParams);
            }

            @Override // android.view.ViewGroup
            public final void addView(View view, int i) {
                this.a.addView(view, i);
            }

            @Override // android.view.ViewGroup
            public final void addView(View view, int i, int i2) {
                this.a.addView(view, i, i2);
            }

            @Override // android.view.ViewGroup
            public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
                throw new IllegalStateException("not support action, please use addView()");
            }

            @Override // android.view.ViewGroup
            public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
                this.a.addView(view, i, layoutParams);
            }

            @Override // android.view.ViewGroup
            public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
                throw new IllegalStateException("not support action, please use addView()");
            }
        };
        r2.setOrientation(1);
        r2.setGravity(16);
        int i = -1;
        extensionWidgetContainer.addView((View) r2, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(extensionWidgetContainer.getContext(), 52.0f)));
        AVPublishExtensionUIContainer aVPublishExtensionUIContainer = new AVPublishExtensionUIContainer(uiContainer.getUseContainer(), r2);
        this.e = r2;
        Iterator<C16YO<?>> it = this.b.iterator();
        while (it.hasNext()) {
            final C16YO<?> next = it.next();
            next.LIZIZ.onCreate(component, aVPublishExtensionUIContainer, bundle, contentType, publishOutput, extensionMisc, new IAVPublishExtension.Callback(next, callback) { // from class: X.16YP
                public final C16YO<?> LIZ;
                public final IAVPublishExtension.Callback LIZIZ;

                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void hideLayer() {
                    this.LIZIZ.hideLayer();
                }

                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void onContentModified() {
                    this.LIZIZ.onContentModified();
                }

                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void onLiveRecordChannelChange(int i2) {
                    this.LIZIZ.onLiveRecordChannelChange(i2);
                }

                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void showLayer(View targetView) {
                    Intrinsics.checkNotNullParameter(targetView, "targetView");
                    this.LIZIZ.showLayer(targetView);
                }

                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void onPrepared() {
                    C1061603yl c1061603yl;
                    C16YO<?> c16yo = this.LIZ;
                    c16yo.LJ = true;
                    final GroupPublishExtension groupPublishExtension = c16yo.LIZJ;
                    ArrayList<C16YO<?>> arrayList = groupPublishExtension.b;
                    int i2 = 0;
                    if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                        Iterator<C16YO<?>> it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if (it2.next().LJ && (i2 = i2 + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    if (i2 == groupPublishExtension.b.size() && (c1061603yl = groupPublishExtension.e) != null) {
                        TimonTransmit.android_view_View_postDelayed(c1061603yl, new Runnable() { // from class: X.16YR
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                GroupPublishExtension groupPublishExtension2 = groupPublishExtension;
                                groupPublishExtension2.i = false;
                                ExtensionState empty = ExtensionState.Companion.getEmpty();
                                groupPublishExtension2.onStateChanged(empty.copy(empty.identity, empty.isAvailable, empty.isSelected, empty.isEnable));
                            }
                        }, 200L);
                    }
                    IAVPublishExtension.Callback.DefaultImpls.onPrepared(this);
                }

                {
                    Intrinsics.checkNotNullParameter(next, "extension");
                    Intrinsics.checkNotNullParameter(callback, "origin");
                    this.LIZ = next;
                    this.LIZIZ = callback;
                }
            });
            i = -1;
        }
        PublishExtensionController publishExtensionControllerLIZ = C0WDC.LIZ(r2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, -2);
        layoutParams.gravity = 16;
        r2.addView(publishExtensionControllerLIZ.LIZ, layoutParams);
        C16YN listener = this.j;
        Intrinsics.checkNotNullParameter(listener, "listener");
        publishExtensionControllerLIZ.LJIIJJI = listener;
        publishExtensionControllerLIZ.LIZ();
        publishExtensionControllerLIZ.LIZJ.setText(this.a.getTitle());
        publishExtensionControllerLIZ.LIZJ.setVisibility(0);
        publishExtensionControllerLIZ.LIZIZ.setImageResource(this.a.getIcon());
        publishExtensionControllerLIZ.LIZIZ.setVisibility(0);
        publishExtensionControllerLIZ.LIZIZ(false);
        this.d = publishExtensionControllerLIZ;
        hide();
        this.a.onCreate(this, extensionMisc);
        this.a.setStateChangedListener(this);
    }
}
