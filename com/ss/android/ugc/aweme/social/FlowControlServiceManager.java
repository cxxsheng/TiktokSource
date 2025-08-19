package com.ss.android.ugc.aweme.social;

import X.C0QQQ;
import X.C0QQR;
import X.C0QQU;
import X.C417920GKd;
import X.C673600QNn;
import X.C673640QNr;
import X.InterfaceC674470QQw;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUICamera;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreview;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublish;
import com.ss.android.ugc.aweme.servicimpl.TabConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.social.flow.RecordWithoutTabNameFlowControlUICamera;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class FlowControlServiceManager implements InterfaceC674470QQw {
    public final List<IFlowControlService> LIZ = new ArrayList();
    public final List<IFlowResultCallback> LIZIZ = new ArrayList();
    public final List<IFlowControlUIAlbum> LIZJ = new ArrayList();
    public final List<IFlowControlUIEditor> LIZLLL = new ArrayList();
    public final List<IFlowControlUICamera> LJ = new ArrayList();
    public final List<IFlowControlUIPublish> LJFF = new ArrayList();
    public final List<IFlowControlUIPreview> LJI = new ArrayList();
    public volatile AtomicBoolean LJII = new AtomicBoolean(false);
    public final List<IFlowResultCallback> LJIIIIZZ = new ArrayList();
    public final List<String> LJIIIZ = new ArrayList();

    public FlowControlServiceManager() {
        LJIILJJIL(new C0QQR());
        LJIILJJIL(new C673640QNr());
        LJIILJJIL(new C0QQQ());
        LJIILJJIL(new C0QQU(null));
        LJIILL(new IFlowControlUICamera() { // from class: X.0KNh
            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUICamera
            public final String getUITag() {
                return "comment_camera_ui_tag";
            }

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUICamera
            public final Map<String, String> getBottomTabCustomNameMap() {
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C739390Ssg.LIZJ(TabConfig.PHOTO_SHORT.getTagResId()), "拍图"));
            }
        });
        LJIILL(new IFlowControlUICamera() { // from class: X.0KNi
            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUICamera
            public final String getUITag() {
                return "ec_comment_flow_control_ui_camera";
            }

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUICamera
            public final Map<String, String> getBottomTabCustomNameMap() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(C739390Ssg.LIZJ(TabConfig.RECORD_COMPLEX_QUICK.getTagResId()), "拍视频");
                return linkedHashMap;
            }
        });
        LJIIJ(new IFlowControlUIEditor() { // from class: X.05Jy
            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
            public final String getUITag() {
                return "CommonFlowControlUIEditor";
            }

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
            public final FlowControlUIEditor getView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new FlowControlUIEditor(context) { // from class: X.05Jv
                    public View a;
                    public DmtTextView b;

                    public final View getNextStepView() {
                        return this.a;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
                    public View getNextView() {
                        return this.a;
                    }

                    public final DmtTextView getTextView() {
                        return this.b;
                    }

                    public final void setNextStepView(View view) {
                        Intrinsics.checkNotNullParameter(view, "<set-?>");
                        this.a = view;
                    }

                    public final void setTextView(DmtTextView dmtTextView) {
                        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
                        this.b = dmtTextView;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
                    public void setNextBtnText(String text) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        this.b.setText(text);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1f31, (ViewGroup) null);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.esd);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.esr);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.flo.CommonFlowControlUIEditorView", "com_ss_android_ugc_aweme_social_flow_CommonFlowControlUIEditorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
            }
        });
        LJIIJ(new IFlowControlUIEditor() { // from class: X.05Jx
            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
            public final String getUITag() {
                return "EccsFlowControlUIEditor";
            }

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
            public final FlowControlUIEditor getView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new FlowControlUIEditor(context) { // from class: X.05Jw
                    public View a;
                    public DmtTextView b;

                    public final View getNextStepView() {
                        return this.a;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
                    public View getNextView() {
                        return this.a;
                    }

                    public final DmtTextView getTextView() {
                        return this.b;
                    }

                    public final void setNextStepView(View view) {
                        Intrinsics.checkNotNullParameter(view, "<set-?>");
                        this.a = view;
                    }

                    public final void setTextView(DmtTextView dmtTextView) {
                        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
                        this.b = dmtTextView;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
                    public void setNextBtnText(String text) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        this.b.setText(text);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1f5c, (ViewGroup) null);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hc__res_0x7f0a33c3);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hc__res_0x7f0a33c5);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.flo.EccsFlowControlUIEditorView", "com_ss_android_ugc_aweme_social_flow_EccsFlowControlUIEditorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
            }
        });
        LJIILL(new RecordWithoutTabNameFlowControlUICamera());
        LJIILJJIL(new C673600QNn());
    }

    @Override // X.InterfaceC674470QQw
    public final void LJFF(String str) {
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LJI, (Function1) new ALambdaS67S1000000_16(str, 27));
    }

    @Override // X.InterfaceC674470QQw
    public final void LJIIL(String str) {
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LJFF, (Function1) new ALambdaS67S1000000_16(str, 28));
    }

    @Override // X.InterfaceC674470QQw
    public final void LIZJ(String actionTag) {
        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LIZ, (Function1) new ALambdaS67S1000000_16(actionTag, 25));
    }

    @Override // X.InterfaceC674470QQw
    public final void LJII(String uiTag) {
        Intrinsics.checkNotNullParameter(uiTag, "uiTag");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LIZLLL, (Function1) new ALambdaS67S1000000_16(uiTag, 26));
    }

    @Override // X.InterfaceC674470QQw
    public final void LJIIIIZZ(IFlowControlUIPreview uiPreview) {
        Intrinsics.checkNotNullParameter(uiPreview, "uiPreview");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LJI, (Function1) new ALambdaS900S0100000_16(uiPreview, 772));
        ((ArrayList) this.LJI).add(uiPreview);
    }

    @Override // X.InterfaceC674470QQw
    public final void LJIIJ(IFlowControlUIEditor uiEditor) {
        Intrinsics.checkNotNullParameter(uiEditor, "uiEditor");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LIZLLL, (Function1) new ALambdaS900S0100000_16(uiEditor, 771));
        this.LIZLLL.add(uiEditor);
    }

    @Override // X.InterfaceC674470QQw
    public final void LJIILIIL(IFlowControlUIPublish uiPublish) {
        Intrinsics.checkNotNullParameter(uiPublish, "uiPublish");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LJFF, (Function1) new ALambdaS900S0100000_16(uiPublish, 773));
        ((ArrayList) this.LJFF).add(uiPublish);
    }

    public final void LJIILJJIL(IFlowControlUIAlbum uiAlbum) {
        Intrinsics.checkNotNullParameter(uiAlbum, "uiAlbum");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LIZJ, (Function1) new ALambdaS900S0100000_16(uiAlbum, 769));
        ((ArrayList) this.LIZJ).add(uiAlbum);
    }

    public final void LJIILL(IFlowControlUICamera uiCamera) {
        Intrinsics.checkNotNullParameter(uiCamera, "uiCamera");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LJ, (Function1) new ALambdaS900S0100000_16(uiCamera, 770));
        ((ArrayList) this.LJ).add(uiCamera);
    }

    @Override // X.InterfaceC674470QQw
    public final void registerFlowControlService(IFlowControlService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LIZ, (Function1) new ALambdaS900S0100000_16(service, CameraPositionConfigMaxFrameSize.DEFAULT));
        ((ArrayList) this.LIZ).add(service);
    }

    @Override // X.InterfaceC674470QQw
    public final IFlowControlUIEditor LIZ(String str) {
        Object next;
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((IFlowControlUIEditor) next).getUITag(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (IFlowControlUIEditor) next;
    }

    @Override // X.InterfaceC674470QQw
    public final IFlowControlUIPreview LIZIZ(String str) {
        IFlowControlUIPreview next;
        Iterator<IFlowControlUIPreview> it = this.LJI.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                IFlowControlUIPreview iFlowControlUIPreview = next;
                if (str != null && Intrinsics.areEqual(iFlowControlUIPreview.getUITag(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Override // X.InterfaceC674470QQw
    public final IFlowControlService LIZLLL(String str) {
        IFlowControlService iFlowControlService = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<IFlowControlService> it = this.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            IFlowControlService next = it.next();
            if (Intrinsics.areEqual(next.getActionTag(), str)) {
                iFlowControlService = next;
                break;
            }
        }
        return iFlowControlService;
    }

    @Override // X.InterfaceC674470QQw
    public final IFlowControlUICamera LJ(String str) {
        IFlowControlUICamera next;
        Iterator<IFlowControlUICamera> it = this.LJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                IFlowControlUICamera iFlowControlUICamera = next;
                if (str != null && Intrinsics.areEqual(iFlowControlUICamera.getUITag(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Override // X.InterfaceC674470QQw
    public final IFlowControlUIPublish LJIIJJI(String str) {
        IFlowControlUIPublish next;
        Iterator<IFlowControlUIPublish> it = this.LJFF.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                IFlowControlUIPublish iFlowControlUIPublish = next;
                if (str != null && Intrinsics.areEqual(iFlowControlUIPublish.getUITag(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Override // X.InterfaceC674470QQw
    public final void registerFlowControlCallback(IFlowResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJII.get()) {
            ((ArrayList) this.LJIIIIZZ).add(callback);
        } else {
            CollectionsKt__MutableCollectionsKt.removeAll((List) this.LIZIZ, (Function1) new ALambdaS900S0100000_16(callback, 767));
            ((ArrayList) this.LIZIZ).add(callback);
        }
    }

    @Override // X.InterfaceC674470QQw
    public final void unRegisterFlowControlCallback(String callbackTag) {
        Intrinsics.checkNotNullParameter(callbackTag, "callbackTag");
        if (this.LJII.get()) {
            ((ArrayList) this.LJIIIZ).add(callbackTag);
        } else {
            CollectionsKt__MutableCollectionsKt.removeAll((List) this.LIZIZ, (Function1) new ALambdaS67S1000000_16(callbackTag, 24));
        }
    }

    @Override // X.InterfaceC674470QQw
    public final boolean LJIIIZ(FlowControl flowControl) {
        Object next;
        Intrinsics.checkNotNullParameter(flowControl, "flowControl");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((IFlowControlService) next).getActionTag(), flowControl.getActionTag())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IFlowControlService iFlowControlService = (IFlowControlService) next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flowControlService:");
        sb.append(iFlowControlService);
        C417920GKd.LJI("AigcUgcFusionAlbum", StringBuilderCache.release(sb));
        if (iFlowControlService != null) {
            iFlowControlService.processFlow(flowControl.getActionParams(), new IFlowResultCallback() { // from class: X.0QQa
                @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                public final String getCallbackTag() {
                    return "FlowControlServiceManager.processFlow";
                }

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                    Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                    Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                    Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                    this.a.LJI(str, flowPage, actionTag, z, i, iFlowResult, mediaSource);
                }
            });
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC674470QQw
    public final void LJI(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        this.LJII.set(true);
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((IFlowResultCallback) it.next()).onResult(str, flowPage, actionTag, z, i, iFlowResult, mediaSource);
        }
        this.LJII.set(false);
        if (!((ArrayList) this.LJIIIIZZ).isEmpty()) {
            Iterator it2 = ((ArrayList) this.LJIIIIZZ).iterator();
            while (it2.hasNext()) {
                registerFlowControlCallback((IFlowResultCallback) it2.next());
            }
            ((ArrayList) this.LJIIIIZZ).clear();
        }
        if (!((ArrayList) this.LJIIIZ).isEmpty()) {
            Iterator it3 = ((ArrayList) this.LJIIIZ).iterator();
            while (it3.hasNext()) {
                unRegisterFlowControlCallback((String) it3.next());
            }
            ((ArrayList) this.LJIIIZ).clear();
        }
    }
}
