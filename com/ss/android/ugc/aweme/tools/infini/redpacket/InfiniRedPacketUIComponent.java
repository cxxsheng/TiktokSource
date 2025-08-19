package com.ss.android.ugc.aweme.tools.infini.redpacket;

import X.AbstractC2274651Dts;
import X.C0GOD;
import X.C0U93;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1385420m2z;
import X.C1385430m30;
import X.C1385480m35;
import X.C1385490m36;
import X.C1385500m37;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C416000GCt;
import X.C500380Jd3;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C756580TfJ;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC767530Twy;
import android.app.Activity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public final class InfiniRedPacketUIComponent extends UISlotComponent<InfiniRedPacketApi, InfiniRedPacketScene, C1385430m30, C1385420m2z> implements InfiniRedPacketApi, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final Lazy h;
    public final Lazy i;
    public final String j;
    public final Function0<C1385430m30> k;
    public final Function0<C1385420m2z> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13454m;
    public final MutableLiveData<String> n;

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final void Wd() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final boolean pi() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final MutableLiveData M8() {
        return this.n;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1385430m30> getDefaultStates() {
        return this.k;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1385420m2z> getSceneActions() {
        return this.l;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, o[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        InfiniRedPacketApiImpl.LIZIZ().Wd();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final void Rg() {
        C1385500m37 c1385500m37 = (C1385500m37) this.h.getValue();
        String uid = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        c1385500m37.getClass();
        Intrinsics.checkNotNullParameter(uid, "uid");
        c1385500m37.LIZ.storeString("lottie_shown_uid", uid);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final boolean ba() {
        C1385500m37 c1385500m37 = (C1385500m37) this.h.getValue();
        String uid = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        c1385500m37.getClass();
        Intrinsics.checkNotNullParameter(uid, "uid");
        return !Intrinsics.areEqual(uid, c1385500m37.LIZ.getString("lottie_shown_uid", ""));
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        String couponId;
        super.onCreate();
        InfiniRedPacketApiImpl.LIZIZ().Gs(this);
        RedPacketInfo redPacketInfo = getCreationData().getRedPacketModel().getRedPacketInfo();
        if (redPacketInfo != null && (couponId = redPacketInfo.getCouponId()) != null) {
            couponId.length();
        }
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS893S0100000_9(this, 988));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniRedPacketUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniRedPacketUIComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniRedPacketUIComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniRedPacketUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniRedPacketUIComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniRedPacketUIComponent.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final Map<String, String> Pg() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String creationId = getCreationData().getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        linkedHashMap.put("creation_id", creationId);
        linkedHashMap.put("enter_from", "video_edit_page");
        String shootWay = getCreationData().getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        linkedHashMap.put("shoot_way", shootWay);
        String shootEnterFrom = getCreationData().getEditReportModel().getShootEnterFrom();
        if (shootEnterFrom != null) {
            str = shootEnterFrom;
        }
        linkedHashMap.put("shoot_enter_from", str);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final void ua() {
        C0U93 c0u93LIZLLL;
        show();
        setState(new ALambdaS913S0100000_29(this, 993));
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = o;
        ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[4])).zo0().LIZIZ((C1385490m36) this.f13454m.getValue());
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.e.getValue(this, kPropertyArr[3]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.RedPacket);
        }
        ((InfiniWindowsPreviewApi) this.d.getValue(this, kPropertyArr[2])).rV("InfiniRedPacket", true);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final void ze() {
        C0U93 c0u93LIZLLL;
        hide();
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = o;
        ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[4])).zo0().LIZJ((C1385490m36) this.f13454m.getValue());
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.e.getValue(this, kPropertyArr[3]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.RedPacket);
        }
        ((InfiniWindowsPreviewApi) this.d.getValue(this, kPropertyArr[2])).rV("InfiniRedPacket", false);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final void Gs(InfiniRedPacketUIComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final void h8(C1385480m35 bean) {
        String businessType;
        String str;
        boolean z;
        String redPacketId;
        boolean z2;
        int i;
        Intrinsics.checkNotNullParameter(bean, "bean");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveRedPacketBean ");
        sb.append(bean);
        C1G59.LJIILJJIL(c1776250wDM, "InfiniRedPacketUIComponent", StringBuilderCache.release(sb));
        RedPacketInfo redPacketInfo = getCreationData().getRedPacketModel().getRedPacketInfo();
        boolean showRedPacketComponentSwitch = false;
        String mgAppId = null;
        RedPacketInfo redPacketInfo2 = redPacketInfo;
        RedPacketInfo redPacketInfo3 = new RedPacketInfo(false, null, null, null, null, null, null, null, null, false, null, false, null);
        if (redPacketInfo != null) {
            showRedPacketComponentSwitch = redPacketInfo.getShowRedPacketComponentSwitch();
        }
        redPacketInfo2.setShowRedPacketComponentSwitch(showRedPacketComponentSwitch);
        if (redPacketInfo != null) {
            businessType = redPacketInfo.getBusinessType();
        } else {
            businessType = null;
        }
        redPacketInfo2.setBusinessType(businessType);
        if (redPacketInfo != null) {
            mgAppId = redPacketInfo.getMgAppId();
        }
        redPacketInfo2.setMgAppId(mgAppId);
        redPacketInfo2.setRpType(2);
        redPacketInfo2.setRedPacketId(bean.LIZIZ);
        String str2 = bean.LIZJ;
        if (str2 != null && str2.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            String creationId = getCreationData().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            sb2.append(creationId);
            sb2.append('_');
            sb2.append(System.currentTimeMillis());
            redPacketInfo2.setRedPacketOrderId(StringBuilderCache.release(sb2));
        } else {
            redPacketInfo2.setRedPacketOrderId(bean.LIZ);
        }
        redPacketInfo2.setRedPacketNum(bean.LIZLLL);
        redPacketInfo2.setCouponId(bean.LIZJ);
        redPacketInfo2.setBizExtra(bean.LJ);
        String str3 = bean.LIZJ;
        if ((str3 == null || str3.length() == 0) && (str = bean.LIZIZ) != null && str.length() != 0) {
            z = true;
        } else {
            z = false;
        }
        redPacketInfo2.setRedPacketHasPaid(z);
        String couponId = redPacketInfo2.getCouponId();
        if ((couponId == null || couponId.length() == 0) && ((redPacketId = redPacketInfo2.getRedPacketId()) == null || redPacketId.length() == 0)) {
            z2 = false;
            redPacketInfo2 = null;
        } else {
            z2 = true;
        }
        getCreationData().getRedPacketModel().setRedPacketInfo(redPacketInfo2);
        Activity activityLJ = C2274291DtI.LJ(this);
        if (z2) {
            i = R.string.__res_0x7f1174ef;
        } else {
            i = R.string.__res_0x7f1174f3;
        }
        String string = activityLJ.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.n.setValue(string);
        if (C416000GCt.LIZ()) {
            GlobalScope globalScope = GlobalScope.INSTANCE;
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            BuildersKt__Builders_commonKt.launch$default(globalScope, C756580TfJ.LIZIZ, null, new InfiniRedPacketUIComponent$updateDraftRpInfo$1(this, null), 2, null);
        } else {
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
            C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0GCv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2268221DjV.LIZ().LJJIIZ();
                    DraftServiceOld draftServiceOld3 = DraftServiceOld.LIZ;
                    String creationId2 = this.a.getCreationData().getEditContextModel().getCreationId();
                    if (creationId2 == null) {
                        creationId2 = C500380Jd3.LIZ();
                    }
                    AwemeDraft awemeDraftQueryDraft = draftServiceOld3.queryDraft(creationId2);
                    if (awemeDraftQueryDraft != null) {
                        awemeDraftQueryDraft.LJJIJ().setRedPacket(this.a.getCreationData().getRedPacketModel());
                        C2268221DjV.LIZ().LJJIIZ();
                        if (draftServiceOld3.LJ(DraftSaveFrom.REDPAKAGE.getUniqueCode(), null, awemeDraftQueryDraft)) {
                            C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "InfiniRedPacketUIComponent", "updateDraftRpInfo success");
                        } else {
                            C1G59.LJII(C1776250wDM.LIZIZ, "InfiniRedPacketUIComponent", "updateDraftRpInfo error");
                        }
                    }
                }
            });
        }
        C1G59.LJIILJJIL(c1776250wDM, "InfiniRedPacketUIComponent", "component redPacketInfo=" + redPacketInfo2);
        String creationId2 = getCreationData().getEditContextModel().getCreationId();
        if (creationId2 != null && !StringsKt__StringsKt.isBlank(creationId2)) {
            C2268221DjV.LIZ().LJJJJJ().saveInfiniCheckPoint(getCreationData(), getCreationData().getEditContextModel().getCreationId(), 1, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniRedPacketUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(705));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1024));
        this.j = "InfiniRedPacketUIComponent";
        this.k = AFLambdaS327S0000000_29.get$arr$(704);
        this.l = new ALambdaS860S0100000_29(this, 1027);
        this.f13454m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1025));
        this.n = new MutableLiveData<>();
    }
}
