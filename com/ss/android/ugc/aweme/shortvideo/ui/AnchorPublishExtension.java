package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0GHI;
import X.C1002310c54;
import X.C1030040cnn;
import X.C1032070cr4;
import X.C1032480crj;
import X.C1042720d8F;
import X.C1499200p0V;
import X.C14XN;
import X.C168Y;
import X.C16X7;
import X.C16YX;
import X.C16YZ;
import X.C16Z1;
import X.C16ZU;
import X.C1EDE;
import X.C207688168t;
import X.C20835716Ym;
import X.C20836516Yu;
import X.C20837616Zf;
import X.C20838916Zs;
import X.C20846016b1;
import X.C756110TeY;
import X.C759920Tkh;
import X.InterfaceC20837316Zc;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS4S0300000_2;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorDotAck;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPanel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.settings.PublishModifyAnchorSettings;
import com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils;
import com.ss.android.ugc.aweme.miniapp.anchor.response.model.GameInfo;
import com.ss.android.ugc.aweme.poi.anchor.AnchorPublishScene;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.AnchorPublishModel;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.services.publish.TopicData;
import com.ss.android.ugc.aweme.services.publish.TopicListData;
import com.ss.android.ugc.aweme.services.publish.anchor.VegaAnchorDeleteReason;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.BusinessGoodsPublishModel;
import com.ss.android.ugc.aweme.shortvideo.model.VenusAnchorInfo;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.external.api.abtest.LiveHighLightStickerConfig;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import com.ss.android.ugc.aweme.utils.AnchorUpdater;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class AnchorPublishExtension extends AbsAVPublishAnchorMobCommonExtension<AnchorPublishModel> {
    public static final /* synthetic */ int B = 0;
    public C20835716Ym a;
    public AVPublishExtensionComponent b;
    public AVPublishContentType c;
    public CommerceModel d;
    public LinearLayout e;
    public Context f;
    public String g;
    public String h;
    public String i;
    public String j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f12557m;
    public AnchorTransData n;
    public boolean o;
    public AnchorPanel p;
    public View q;
    public C1032480crj r;
    public AnchorClickSource s;
    public DmtTextView v;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12558t = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 576));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(309));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 577));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(311));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(862));
    public final C1042720d8F z = new JsEventSubscriber() { // from class: X.0d8F
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            if (params != null) {
                JSONObject jSONObject = new JSONObject();
                String string = params.getString("id");
                String str = "";
                if (string == null) {
                    string = "";
                }
                jSONObject.put("id", string);
                String string2 = params.getString("name");
                if (string2 == null) {
                    string2 = "";
                }
                jSONObject.put("keyword", string2);
                int type = AnchorBusinessType.MEDIUM.getTYPE();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                String string3 = params.getString("name");
                if (string3 == null) {
                    string3 = "";
                }
                String string4 = params.getString("type_name");
                if (string4 != null) {
                    str = string4;
                }
                EventBusWrapper.post(new C16YH(new AnchorTransData("user_click", type, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, string3, str, 1, "", null, null)));
            }
        }
    };
    public final Lazy A = LazyKt__LazyJVMKt.lazy((AnchorPublishExtension$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AnchorPublishExtension$handler$2_invoke");
            return transmitHandler;
        }
    });

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "AnchorPublishExtension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0b1b  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x05e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:380:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v128, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(final com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent r35, com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer r36, android.os.Bundle r37, final com.ss.android.ugc.aweme.services.publish.AVPublishContentType r38, com.ss.android.ugc.aweme.services.publish.PublishOutput r39, final com.ss.android.ugc.aweme.services.publish.ExtensionMisc r40, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback r41) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension.onCreate(com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent, com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer, android.os.Bundle, com.ss.android.ugc.aweme.services.publish.AVPublishContentType, com.ss.android.ugc.aweme.services.publish.PublishOutput, com.ss.android.ugc.aweme.services.publish.ExtensionMisc, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension$Callback):void");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final Object provideExtensionData() {
        return new AnchorPublishModel();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class AnchorClickSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnchorClickSource[] $VALUES;
        public static final AnchorClickSource NORMAL;
        public static final AnchorClickSource REPLACE;

        public static EnumEntries<AnchorClickSource> getEntries() {
            return $ENTRIES;
        }

        public static AnchorClickSource[] values() {
            return (AnchorClickSource[]) $VALUES.clone();
        }

        static {
            AnchorClickSource anchorClickSource = new AnchorClickSource("NORMAL", 0);
            NORMAL = anchorClickSource;
            AnchorClickSource anchorClickSource2 = new AnchorClickSource("REPLACE", 1);
            REPLACE = anchorClickSource2;
            AnchorClickSource[] anchorClickSourceArr = {anchorClickSource, anchorClickSource2};
            $VALUES = anchorClickSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(anchorClickSourceArr);
        }

        public static AnchorClickSource valueOf(String str) {
            return (AnchorClickSource) Enum.valueOf(AnchorClickSource.class, str);
        }

        public AnchorClickSource(String str, int i) {
        }
    }

    public final List<AnchorPublishStruct> LJIIIZ() {
        return (List) this.f12558t.getValue();
    }

    public final AVPublishExtensionComponent LJIIJJI() {
        AVPublishExtensionComponent aVPublishExtensionComponent = this.b;
        if (aVPublishExtensionComponent != null) {
            return aVPublishExtensionComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("component");
        return null;
    }

    public final LinearLayout LJIIL() {
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("container");
        return null;
    }

    public final AVPublishContentType LJIILIIL() {
        AVPublishContentType aVPublishContentType = this.c;
        if (aVPublishContentType != null) {
            return aVPublishContentType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentType");
        return null;
    }

    public final Context LJIILJJIL() {
        Context context = this.f;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final CommerceModel LJIILL() {
        CommerceModel commerceModel = this.d;
        if (commerceModel != null) {
            return commerceModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("data");
        return null;
    }

    public final C20835716Ym LJIILLIIL() {
        C20835716Ym c20835716Ym = this.a;
        if (c20835716Ym != null) {
            return c20835716Ym;
        }
        Intrinsics.throwUninitializedPropertyAccessException("delegate");
        return null;
    }

    public final boolean LJIIZILJ() {
        return ((Boolean) this.y.getValue()).booleanValue();
    }

    public final void LJJIIZI() {
        LJJIJ();
        LJJIL(true);
        getExtensionMisc().getExtensionDataRepo().getAnchorExtensionShowPoi().setValue(Boolean.FALSE);
    }

    public final void LJJIJIIJIL() {
        super.onResume();
        List<AnchorPublishStruct> listLJIIIZ = LJIIIZ();
        if (listLJIIIZ != null) {
            for (AnchorPublishStruct anchorPublishStruct : listLJIIIZ) {
                anchorPublishStruct.LJIIL = getExtensionMisc();
                anchorPublishStruct.LJIIJJI = new ALambdaS567S0200000_42(this, anchorPublishStruct, 52);
            }
        }
    }

    public final CommerceModel LJIIJ() {
        CommerceModel commerceModel;
        C16YZ publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            return new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        return commerceModel;
    }

    public final void LJIL() {
        Anchor anchor;
        Iterator<AnchorPublishStruct> it;
        if ((C20836516Yu.LIZ(LJIILL()) == AnchorBusinessType.SHOP.getTYPE() && Intrinsics.areEqual(getExtensionMisc().getExtensionDataRepo().getWithStarAtlasOrderGoods().getValue(), Boolean.TRUE)) || ((anchor = LJIILL().getAnchor()) != null && anchor.getSource() == 999)) {
            getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().setValue(null);
        }
        List<AnchorPublishStruct> listLJIIIZ = LJIIIZ();
        if (listLJIIIZ != null && (it = listLJIIIZ.iterator()) != null) {
            while (it.hasNext()) {
                if (it.next().LJIIJ()) {
                    it.remove();
                }
            }
        }
    }

    public final void LJJIJ() {
        View view;
        LJJJJ(null);
        LJJJIL(null);
        LJJJI(null);
        LJJJJI(null);
        LJJJ(null);
        LJJIJIL(null);
        DmtTextView dmtTextView = this.v;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        if (LJIILLIIL().q && (view = this.q) != null) {
            view.setVisibility(0);
        }
        LJJIJL();
        LJIILLIIL().LJI(getExtensionMisc());
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isFixAnchorMobParams()) {
            CommerceModel commerceModelLJIIJ = LJIIJ();
            commerceModelLJIIJ.setAddAnchor(false);
            commerceModelLJIIJ.setHasUserOperateAnchor(false);
            commerceModelLJIIJ.setAnchorType(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        EventCenter.unregisterJsEventSubscriber("publish_medium_anchor_select_result", this.z);
        List<AnchorPublishStruct> listLJIIIZ = LJIIIZ();
        if (listLJIIIZ != null) {
            for (AnchorPublishStruct anchorPublishStruct : listLJIIIZ) {
                AFLambdaS340S0000000_42 aFLambdaS340S0000000_42 = AFLambdaS340S0000000_42.get$arr$(310);
                anchorPublishStruct.getClass();
                Intrinsics.checkNotNullParameter(aFLambdaS340S0000000_42, "<set-?>");
                anchorPublishStruct.LJIIJJI = aFLambdaS340S0000000_42;
                anchorPublishStruct.LJIIL = null;
            }
        }
        Disposable disposable = this.f12557m;
        if (disposable != null) {
            disposable.dispose();
        }
        boolean zLIZIZ = AnchorDotAck.LIZIZ();
        AnchorBusinessType anchorBusinessType = AnchorBusinessType.POI_TRADE_GOODS_ANCHOR;
        int type = anchorBusinessType.getTYPE();
        String str = this.g;
        if (str == null) {
            str = "";
        }
        if (zLIZIZ && type == anchorBusinessType.getTYPE()) {
            LJIILLIIL().LIZ(false);
            AnchorDotAck.LIZ(type, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        int i;
        String id;
        int iLIZ;
        boolean zShouldShowAnchorExtension = shouldShowAnchorExtension();
        getExtensionMisc().getExtensionDataRepo().getAnchorExtension().setValue(Boolean.valueOf(zShouldShowAnchorExtension));
        C20835716Ym c20835716YmLJIILLIIL = LJIILLIIL();
        boolean z = false;
        if (zShouldShowAnchorExtension) {
            i = 0;
        } else {
            i = 8;
        }
        c20835716YmLJIILLIIL.setVisibility(i);
        if (zShouldShowAnchorExtension) {
            if (AnchorDotAck.LIZIZ()) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", "video_post_page");
                eventMapBuilder.appendParam("position", "add_label");
                eventMapBuilder.appendParam("label_business_type", AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("life_publish_reddot_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension", "com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension", "checkShouldShowTradeDot", "()V", "0");
                LJIILLIIL().LIZ(true);
            } else {
                LJIILLIIL().LIZ(false);
            }
            if (getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue() != null) {
                z = true;
            }
            Integer numValueOf = Integer.valueOf(C20836516Yu.LIZ(LJIILL()));
            Anchor anchor = LJIILL().getAnchor();
            if (anchor != null) {
                id = anchor.getId();
            } else {
                id = null;
            }
            mobShow(z, numValueOf, true, id);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("anchor show: ");
            AnchorTransData value = getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue();
            if (value != null) {
                iLIZ = value.getBusinessType();
            } else {
                iLIZ = C20836516Yu.LIZ(LJIILL());
            }
            sb.append(iLIZ);
            ALog.d("AnchorPublishExtension", StringBuilderCache.release(sb));
        }
    }

    public final void LJJIJL() {
        List<AnchorPublishStruct> listLIZ;
        if (LJIIIZ() != null && this.v == null && (listLIZ = C756110TeY.LIZ(LJIILL())) != null && listLIZ.size() > 0 && C20836516Yu.LIZ(LJIILL()) == AnchorBusinessType.NO_TYPE.getTYPE()) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                ((AnchorPublishStruct) it.next()).LJIIJJI();
            }
            List<AnchorPublishStruct> listLJIIIZ = LJIIIZ();
            if (listLJIIIZ != null) {
                listLJIIIZ.add(0, listLIZ.get(0));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIILLIIL(), new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(LJIILJJIL(), 40.0f)));
            LinearLayout linearLayoutLJIIL = LJIIL();
            DmtTextView dmtTextView = new DmtTextView(LJIILJJIL());
            linearLayoutLJIIL.addView(dmtTextView, -2, (int) UIUtils.dip2Px(dmtTextView.getContext(), 20.0f));
            dmtTextView.setTextSize(13.0f);
            StringBuilder sb = new StringBuilder(dmtTextView.getContext().getString(R.string.__res_0x7f110392));
            List<AnchorPublishStruct> listLIZ2 = C756110TeY.LIZ(LJIILL());
            if (listLIZ2 != null) {
                Iterator<T> it2 = listLIZ2.iterator();
                while (it2.hasNext()) {
                    String title = ((AnchorPublishStruct) it2.next()).getTitle();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(title);
                    sb2.append(' ');
                    sb.append(StringBuilderCache.release(sb2));
                }
            }
            dmtTextView.setText(sb.toString());
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060096));
            dmtTextView.setPadding(45, 0, 0, 0);
            dmtTextView.setMaxEms(18);
            dmtTextView.setMaxLines(1);
            dmtTextView.setSingleLine();
            this.v = dmtTextView;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("params_for_special", "game_platform");
            eventMapBuilderNewBuilder.appendParam("target_app_id", "2210");
            eventMapBuilderNewBuilder.appendParam("request_id", LJIILL().getZipUri());
            eventMapBuilderNewBuilder.appendParam("game_name", listLIZ.get(0).getTitle());
            eventMapBuilderNewBuilder.appendParam("game_id", ((GameInfo) GsonUtil.fromJson(listLIZ.get(0).LIZLLL(), GameInfo.class)).getId());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("gc_bind_show_words", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension", "com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension", "showRecommendAnchor", "()V", "0");
        }
    }

    public final void LJJIJLIJ() {
        String string;
        MutableLiveData<PoiStruct> selectPoi;
        PoiStruct value;
        if (LJIIZILJ() && this.s == AnchorClickSource.REPLACE) {
            Boolean value2 = getExtensionMisc().getExtensionDataRepo().isPoiListAdd().getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value2, bool)) {
                string = LJIILJJIL().getString(R.string.__res_0x7f118c22);
            } else if (Intrinsics.areEqual(getExtensionMisc().getExtensionDataRepo().isPoiAdd().getValue(), bool)) {
                ExtensionDataRepo extensionDataRepo = getExtensionMisc().getExtensionDataRepo();
                if (extensionDataRepo != null && (selectPoi = extensionDataRepo.getSelectPoi()) != null && (value = selectPoi.getValue()) != null && value.isCommerceIntention) {
                    string = LJIILJJIL().getString(R.string.__res_0x7f118c23);
                } else {
                    string = LJIILJJIL().getString(R.string.__res_0x7f118c21);
                }
            } else if (Intrinsics.areEqual(getExtensionMisc().getExtensionDataRepo().isPoiGoodsAdd().getValue(), bool)) {
                string = LJIILJJIL().getString(R.string.__res_0x7f118c20);
            } else {
                string = "";
            }
            Intrinsics.checkNotNull(string);
            if (!TextUtils.isEmpty(string)) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, LJIILJJIL(), string, null, null, 0, false, null, false, 252, null);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
                eventMapBuilderNewBuilder.appendParam("enter_method", "click_label");
                eventMapBuilderNewBuilder.appendParam("user_type", getExtensionMisc().getExtensionDataRepo().getPoiUserType().getValue());
                eventMapBuilderNewBuilder.appendParam("creation_id", getExtensionMisc().getMobParam().getCreationId());
                eventMapBuilderNewBuilder.appendParam("toast_type", "cancel_poi");
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("show_change_poi_tag_tips", mapBuilder);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        AnchorPanel anchorPanel;
        List<AnchorPublishStruct> listLJIIIZ;
        Anchor anchor;
        String type;
        String id;
        Anchor anchor2 = LJIILL().getAnchor();
        if (anchor2 != null && anchor2.getSource() == 10) {
            return false;
        }
        Anchor anchor3 = LJIILL().getAnchor();
        if (anchor3 != null && anchor3.getType() == AnchorBusinessType.ORDER_SHOW_ANCHOR.getTYPE()) {
            return false;
        }
        Anchor anchor4 = LJIILL().getAnchor();
        if ((anchor4 != null && anchor4.getType() == AnchorBusinessType.AR_ANCHOR.getTYPE()) || this.k) {
            return false;
        }
        AnchorTransData checkingAnchor = null;
        String title = null;
        if (LJIIIZ() == null || ((listLJIIIZ = LJIIIZ()) != null && listLJIIIZ.size() == 0)) {
            if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsStandardizationUIOptOpen(LJIILIIL()) && (anchorPanel = this.p) != null && anchorPanel.tryGetExtraAnchor() != null) {
                return true;
            }
            GameAnchorUtils gameAnchorUtils = GameAnchorUtils.LIZ;
            AnchorTransData value = getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue();
            gameAnchorUtils.getClass();
            if (GameAnchorUtils.LJFF(value)) {
                return true;
            }
            AnchorChecker anchorChecker = getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getAnchorChecker();
            if (anchorChecker != null) {
                checkingAnchor = anchorChecker.getCheckingAnchor();
            }
            if (GameAnchorUtils.LJFF(checkingAnchor)) {
                return true;
            }
            return false;
        }
        List<AnchorPublishStruct> listLJIIIZ2 = LJIIIZ();
        Intrinsics.checkNotNull(listLJIIIZ2);
        if (listLJIIIZ2.size() == 1) {
            if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isPublishAnchorsPolymerizeV1Open(LJIILIIL())) {
                return true;
            }
            List<AnchorPublishStruct> listLJIIIZ3 = LJIIIZ();
            Intrinsics.checkNotNull(listLJIIIZ3);
            int type2 = listLJIIIZ3.get(0).getType();
            AnchorBusinessType anchorBusinessType = AnchorBusinessType.SHOP;
            if (type2 == anchorBusinessType.getTYPE() && (anchor = LJIILL().getAnchor()) != null && anchor.getType() == anchorBusinessType.getTYPE()) {
                Mission mission = LJIILL().getMission();
                if (mission != null) {
                    type = mission.getType();
                } else {
                    type = null;
                }
                if (Intrinsics.areEqual(type, "3")) {
                    Mission mission2 = LJIILL().getMission();
                    if (mission2 != null) {
                        id = mission2.getId();
                    } else {
                        id = null;
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(id)) {
                        Anchor anchor5 = LJIILL().getAnchor();
                        if (anchor5 != null) {
                            title = anchor5.getTitle();
                        }
                        getExtensionMisc().getExtensionDataRepo().getRestoreGoodsPublishModel().setValue(GsonProtectorUtils.toJson(new Gson(), new BusinessGoodsPublishModel("", title)));
                    }
                }
            }
            List<AnchorPublishStruct> listLJIIIZ4 = LJIIIZ();
            Intrinsics.checkNotNull(listLJIIIZ4);
            if (listLJIIIZ4.get(0).getType() == AnchorBusinessType.VENUS.getTYPE()) {
                return true;
            }
            return false;
        }
        List<AnchorPublishStruct> listLJIIIZ5 = LJIIIZ();
        Intrinsics.checkNotNull(listLJIIIZ5);
        if (listLJIIIZ5.size() > 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0219  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 753
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension.LJJIFFI():void");
    }

    public final boolean LJIJJ(ExtensionMisc extensionMisc) {
        String contentType;
        if (extensionMisc != null) {
            contentType = extensionMisc.getContentType();
        } else {
            contentType = null;
        }
        return Intrinsics.areEqual(contentType, "multi_photo");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void finishCommandFromMiniApp(C16X7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        AnchorPanel anchorPanel = this.p;
        if (anchorPanel != null) {
            anchorPanel.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        LJIL();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        LJIL();
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onStickyAnchor(final C1030040cnn c1030040cnn) {
        if (c1030040cnn == null) {
            return;
        }
        EventBus.getDefault().removeStickyEvent(c1030040cnn);
        ((Handler) this.A.getValue()).post(new Runnable() { // from class: X.16ZY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onAsyncAnchor(new C16YH(c1030040cnn.LIZ));
            }
        });
    }

    public static List LIZ(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C20837616Zf((AnchorPublishStruct) it.next()));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public final boolean LJIJI(Integer num) {
        List<AnchorPublishStruct> listLJIIIZ = LJIIIZ();
        if (listLJIIIZ != null && (!(listLJIIIZ instanceof Collection) || !listLJIIIZ.isEmpty())) {
            Iterator<T> it = listLJIIIZ.iterator();
            while (it.hasNext()) {
                int type = ((AnchorPublishStruct) it.next()).getType();
                if (num != null && type == num.intValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LJJIIZ(String str) {
        String strOptString;
        if (str == null) {
            return;
        }
        try {
            strOptString = new JSONObject(str).optString("draftId");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.anc6", "rececins18drid", "java/lang/Exception", ProfileManager.VERSION);
            strOptString = null;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            this.j = strOptString;
        }
    }

    public final void LJJJ(AnchorTransData anchorTransData) {
        IExtensionEditModelDelegate modelDelegate;
        BaseShortVideoContext editModel;
        String id;
        ExtensionMisc extensionMisc = getExtensionMisc();
        if (extensionMisc == null || (modelDelegate = extensionMisc.getModelDelegate()) == null || (editModel = modelDelegate.getEditModel()) == null || !LIZJ(editModel, "douyin_interset_activity")) {
            return;
        }
        if (anchorTransData != null) {
            id = anchorTransData.getId();
        } else {
            id = null;
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().setShowAnchorInSourceInfo(editModel, Intrinsics.areEqual(id, "awsgjqjlogda7"));
    }

    public final void LJJJJ(AnchorTransData anchorTransData) {
        IExtensionEditModelDelegate modelDelegate;
        BaseShortVideoContext editModel;
        ExtensionMisc extensionMisc = getExtensionMisc();
        if (extensionMisc != null && (modelDelegate = extensionMisc.getModelDelegate()) != null && (editModel = modelDelegate.getEditModel()) != null) {
            boolean zLIZJ = LIZJ(editModel, "beautyme");
            boolean zLIZJ2 = LIZJ(editModel, "beautyme");
            if (!zLIZJ && !zLIZJ2) {
                return;
            }
            Integer numValueOf = null;
            IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
            if (anchorTransData != null) {
                numValueOf = Integer.valueOf(anchorTransData.getBusinessType());
            }
            iAVPublishServicePublishService.setShowAnchorInSourceInfo(editModel, C759920Tkh.LIZ(numValueOf));
        }
    }

    public final void LJJJJI(AnchorTransData anchorTransData) {
        IExtensionEditModelDelegate modelDelegate;
        BaseShortVideoContext editModel;
        String id;
        ExtensionMisc extensionMisc = getExtensionMisc();
        if (extensionMisc == null || (modelDelegate = extensionMisc.getModelDelegate()) == null || (editModel = modelDelegate.getEditModel()) == null || !LIZJ(editModel, "xinghui")) {
            return;
        }
        if (anchorTransData != null) {
            id = anchorTransData.getId();
        } else {
            id = null;
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().setShowAnchorInSourceInfo(editModel, Intrinsics.areEqual(id, "awb0ecn0juojto47"));
    }

    public final void LJIJJLI(AnchorPublishStruct anchorPublishStruct) {
        if (anchorPublishStruct == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "label_panel");
        if (anchorPublishStruct.getType() == AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()) {
            linkedHashMap.putAll(C16Z1.LJ(LJIILIIL(), getExtensionMisc()));
            linkedHashMap.put("entrance_type", "multi");
        }
        C207688168t c207688168t = new C207688168t(new C168Y("add_label", linkedHashMap));
        c207688168t.LJFF(C1499200p0V.LIZ(anchorPublishStruct, "label_panel"));
        c207688168t.LIZJ();
    }

    public final void LJJIJIIJI(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_label");
        eventMapBuilderNewBuilder.appendParam("user_type", getExtensionMisc().getExtensionDataRepo().getPoiUserType().getValue());
        eventMapBuilderNewBuilder.appendParam("creation_id", getExtensionMisc().getMobParam().getCreationId());
        eventMapBuilderNewBuilder.appendParam("click_type", str);
        eventMapBuilderNewBuilder.appendParam("toast_type", "cancel_poi");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("click_guide_change_poi_tag_toast", mapBuilder);
    }

    public final void LJJIL(boolean z) {
        List<C1032070cr4> list;
        if (z) {
            View view = this.q;
            if (view != null) {
                view.setVisibility(0);
            }
            C1032480crj c1032480crj = this.r;
            if (c1032480crj != null) {
                list = c1032480crj.a;
            } else {
                list = null;
            }
            C16YX.LIZ(list, getExtensionMisc());
            LJIILLIIL().setAlpha(1.0f);
            LJIILLIIL().setEnable(true);
            LJIILLIIL().getLeftDrawableView().setEnabled(true);
            return;
        }
        View view2 = this.q;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        LJIILLIIL().setAlpha(0.5f);
        LJIILLIIL().setEnable(false);
        LJIILLIIL().getLeftDrawableView().setEnabled(false);
        boolean zLIZIZ = AnchorDotAck.LIZIZ();
        AnchorBusinessType anchorBusinessType = AnchorBusinessType.POI_TRADE_GOODS_ANCHOR;
        int type = anchorBusinessType.getTYPE();
        String str = this.g;
        if (str == null) {
            str = "";
        }
        if (!zLIZIZ || type != anchorBusinessType.getTYPE()) {
            return;
        }
        LJIILLIIL().LIZ(false);
        AnchorDotAck.LIZ(type, str);
    }

    public final void LJJJI(AnchorTransData anchorTransData) {
        IExtensionEditModelDelegate modelDelegate;
        BaseShortVideoContext editModel;
        String id;
        String id2;
        EditReportModel editReportModel;
        BaseShortVideoContext editModel2;
        ExtensionMisc extensionMisc = getExtensionMisc();
        if (extensionMisc == null || (modelDelegate = extensionMisc.getModelDelegate()) == null || (editModel = modelDelegate.getEditModel()) == null || !LIZLLL(editModel, "dreamina", "awtevpmmurz2w6kh")) {
            return;
        }
        if (anchorTransData != null) {
            id = anchorTransData.getId();
        } else {
            id = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(id, "awtevpmmurz2w6kh");
        IExternalService.Companion companion = IExternalService.Companion;
        IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService();
        boolean z = !zAreEqual;
        if (anchorTransData != null) {
            id2 = anchorTransData.getId();
        } else {
            id2 = null;
        }
        IExtensionEditModelDelegate modelDelegate2 = getExtensionMisc().getModelDelegate();
        if (modelDelegate2 != null && (editModel2 = modelDelegate2.getEditModel()) != null) {
            editReportModel = editModel2.getEditReportModel();
        } else {
            editReportModel = null;
        }
        iAVPublishServicePublishService.trackVegaAnchor(z, id2, editReportModel, VegaAnchorDeleteReason.OTHER);
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().setShowAnchorInSourceInfo(editModel, zAreEqual);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAddTopicEvent(C20838916Zs c20838916Zs) {
        TopicListData topicListData;
        List<TopicData> topicList;
        String strRelease = "";
        if (c20838916Zs != null && (topicListData = c20838916Zs.LIZ) != null && (topicList = topicListData.getTopicList()) != null) {
            IPublishService.IPublishDataContainer publishDataContainer = getExtensionMisc().getPublishDataContainer();
            if (publishDataContainer != null) {
                publishDataContainer.addTopicToPublish(topicList);
            }
            for (Object obj : topicList) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(obj);
                sb.append(", ");
                strRelease = StringBuilderCache.release(sb);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("receive publishTopicEvent, toplist = [");
        sb2.append(strRelease);
        sb2.append(']');
        ALog.i("AnchorPublishExtension", StringBuilderCache.release(sb2));
    }

    public final void LJII(ExtensionMisc extensionMisc) {
        AnchorTransData value;
        List<AnchorPublishStruct> listLJIIIZ;
        AnchorTransData value2 = extensionMisc.getExtensionDataRepo().getUpdateAnchor().getValue();
        if (value2 != null && value2.getBusinessType() == AnchorBusinessType.SHOP.getTYPE()) {
            extensionMisc.getExtensionDataRepo().getRevertLinkAction().invoke();
        }
        AnchorTransData value3 = extensionMisc.getExtensionDataRepo().getUpdateAnchor().getValue();
        if ((value3 != null && value3.getBusinessType() == AnchorBusinessType.MICRO_APP.getTYPE()) || ((value = extensionMisc.getExtensionDataRepo().getUpdateAnchor().getValue()) != null && value.getBusinessType() == AnchorBusinessType.MICRO_GAME.getTYPE())) {
            extensionMisc.getExtensionDataRepo().getRemoveStarAtlasTag().invoke();
        }
        AnchorTransData value4 = extensionMisc.getExtensionDataRepo().getUpdateAnchor().getValue();
        if (value4 != null && value4.getBusinessType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
            extensionMisc.getExtensionDataRepo().getWithPoiOrGoodsAnchor().postValue(Boolean.FALSE);
        }
        LJJIIZI();
        MutableLiveData<Boolean> locationState = extensionMisc.getExtensionDataRepo().getLocationState();
        Boolean bool = Boolean.TRUE;
        locationState.setValue(bool);
        extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
        extensionMisc.getExtensionDataRepo().getLinkState().setValue(bool);
        extensionMisc.getExtensionDataRepo().getUpdateAnchor().setValue(null);
        extensionMisc.getExtensionDataRepo().getAnchorExtensionShowPoi().setValue(Boolean.FALSE);
        if ((LJIIIZ() == null || ((listLJIIIZ = LJIIIZ()) != null && listLJIIIZ.size() == 0)) && !shouldShowAnchorExtension()) {
            LJIILLIIL().setVisibility(8);
        }
    }

    public final void LJJI(ExtensionMisc extensionMisc) {
        String strLJFF;
        Object next;
        String strLJIIIIZZ;
        String strLJIIIIZZ2;
        Iterator<T> it = C20846016b1.LIZIZ.getAnchorList().iterator();
        while (true) {
            strLJFF = null;
            if (it.hasNext()) {
                next = it.next();
                if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.LUNA_MUSIC.getTYPE()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) next;
        if (anchorPublishStruct != null && (strLJIIIIZZ2 = anchorPublishStruct.LJIIIIZZ()) != null && strLJIIIIZZ2.length() != 0) {
            if (anchorPublishStruct != null) {
                strLJIIIIZZ = anchorPublishStruct.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
        } else {
            strLJIIIIZZ = "//music_streaming/select_luna_music";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(LJIILJJIL(), strLJIIIIZZ);
        smartRouteBuildRoute.withParam("music_id", extensionMisc.getMusicId());
        smartRouteBuildRoute.withParam("enter_from", extensionMisc.getMobParam().getEnterFrom());
        smartRouteBuildRoute.withParam("shoot_way", extensionMisc.getMobParam().getShootWay());
        if (anchorPublishStruct != null) {
            strLJFF = anchorPublishStruct.LJFF();
        }
        smartRouteBuildRoute.withParam("anchor_extra", strLJFF);
        smartRouteBuildRoute.withParam("previous_page", "publisher_star_single_song");
        smartRouteBuildRoute.withParam("queue_type", "publisher_star_single_song");
        smartRouteBuildRoute.withParam("intent_key_is_root", true);
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(com.ss.android.ugc.aweme.services.publish.ExtensionMisc r6) {
        /*
            r5 = this;
            X.16b1 r0 = X.C20846016b1.LIZIZ
            java.util.List r0 = r0.getAnchorList()
            r3 = 0
            if (r0 == 0) goto L87
            java.util.Iterator r2 = r0.iterator()
        Ld:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L85
            java.lang.Object r4 = r2.next()
            r0 = r4
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct r0 = (com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct) r0
            int r1 = r0.getType()
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType r0 = com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType.MUSIC_PLAYLIST
            int r0 = r0.getTYPE()
            if (r1 != r0) goto Ld
        L26:
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct r4 = (com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct) r4
            if (r4 == 0) goto L88
            java.lang.String r0 = r4.LJIIIIZZ()
            if (r0 == 0) goto L88
            int r0 = r0.length()
            if (r0 == 0) goto L88
            if (r4 == 0) goto L83
            java.lang.String r1 = r4.LJIIIIZZ()
        L3c:
            android.content.Context r0 = r5.LJIILJJIL()
            com.bytedance.router.SmartRoute r2 = com.bytedance.router.SmartRouter.buildRoute(r0, r1)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "video_post_page"
            r2.withParam(r1, r0)
            if (r4 == 0) goto L53
            java.lang.String r1 = r4.getTitle()
            if (r1 != 0) goto L55
        L53:
            java.lang.String r1 = ""
        L55:
            java.lang.String r0 = "anchor_title"
            r2.withParam(r0, r1)
            com.ss.android.ugc.aweme.services.publish.MobParam r0 = r6.getMobParam()
            java.lang.String r1 = r0.getShootWay()
            java.lang.String r0 = "shoot_way"
            r2.withParam(r0, r1)
            com.ss.android.ugc.aweme.services.publish.MobParam r0 = r6.getMobParam()
            java.lang.String r1 = r0.getCreationId()
            java.lang.String r0 = "creation_id"
            r2.withParam(r0, r1)
            if (r4 == 0) goto L7a
            java.lang.String r3 = r4.LJFF()
        L7a:
            java.lang.String r0 = "anchor_extra"
            r2.withParam(r0, r3)
            r2.open()
            return
        L83:
            r1 = r3
            goto L3c
        L85:
            r4 = r3
            goto L26
        L87:
            r4 = r3
        L88:
            java.lang.String r1 = "//music_streaming/playlist"
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension.LJJII(com.ss.android.ugc.aweme.services.publish.ExtensionMisc):void");
    }

    public final void LJJIII(boolean z) {
        String str;
        if (C20836516Yu.LIZ(LJIILL()) == AnchorBusinessType.NO_TYPE.getTYPE() || !z) {
            List<AnchorPublishStruct> anchorList = C20846016b1.LIZIZ.getAnchorList();
            Object obj = null;
            if (anchorList != null) {
                Iterator<T> it = anchorList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.VENUS.getTYPE()) {
                        obj = next;
                        break;
                    }
                }
                AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) obj;
                if (anchorPublishStruct != null) {
                    if (!z || AccountProxyService.userService().getCurUser().getVxeTag() > 1000) {
                        AnchorUpdater updateAnchor = getExtensionMisc().getExtensionDataRepo().getUpdateAnchor();
                        if (z) {
                            str = "outer_add";
                        } else {
                            str = "user_click";
                        }
                        int type = AnchorBusinessType.VENUS.getTYPE();
                        UrlModel urlModelLJI = anchorPublishStruct.LJI();
                        String title = anchorPublishStruct.getTitle();
                        String json = GsonProtectorUtils.toJson(new Gson(), new VenusAnchorInfo(AccountProxyService.userService().getCurSecUserId()));
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        AnchorTransData anchorTransData = new AnchorTransData(str, type, json, title, "", 1, "", urlModelLJI, null);
                        anchorTransData.setPassiveAnchor(z);
                        updateAnchor.setValue(anchorTransData);
                    }
                }
            }
        }
    }

    public final void LJJIJIL(AnchorTransData anchorTransData) {
        Integer numValueOf;
        Boolean canModifyAnchor;
        CommerceModel commerceModelLJIIJ = LJIIJ();
        Anchor anchor = commerceModelLJIIJ.getAnchor();
        if (anchor == null) {
            anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
        }
        int iIntValue = 0;
        String anchorContent = null;
        if (anchorTransData != null) {
            anchor.setType(anchorTransData.getBusinessType());
            anchor.setContent(anchorTransData.getAnchorContent());
            anchor.setTitle(anchorTransData.getTitle());
            anchor.setTag(anchorTransData.getAnchorTag());
            anchor.setId(anchorTransData.getId());
            anchor.setIcon(anchorTransData.getAnchorIcon());
            Integer source = anchorTransData.getSource();
            if (source != null) {
                iIntValue = source.intValue();
            }
            anchor.setSource(iIntValue);
            Map<String, String> publishParams = anchorTransData.getPublishParams();
            if (publishParams != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(publishParams);
                anchor.getPublishParams().clear();
                anchor.getPublishParams().putAll(linkedHashMap);
            }
            Map<String, String> finishEventParams = anchorTransData.getFinishEventParams();
            if (finishEventParams != null) {
                anchor.getLifePublishFinishParams().clear();
                anchor.getLifePublishFinishParams().putAll(finishEventParams);
            }
            anchor.setSilentAdd(anchorTransData.isSilentAdd());
            anchor.setFrom(anchorTransData.getFrom());
        } else {
            anchor.setType(AnchorBusinessType.NO_TYPE.getTYPE());
            anchor.setId("");
            anchor.setIcon(null);
            anchor.setContent("");
            anchor.setSource(0);
            anchor.getPublishParams().clear();
            anchor.getLifePublishFinishParams().clear();
            anchor.setTitle("");
            anchor.setTag("");
            anchor.setSilentAdd(null);
            anchor.setFrom(null);
            commerceModelLJIIJ.setSeedId("");
            commerceModelLJIIJ.setSeedName("");
        }
        if (PublishModifyAnchorSettings.INSTANCE.enable()) {
            if (anchorTransData != null) {
                canModifyAnchor = anchorTransData.getCanModifyAnchor();
            } else {
                canModifyAnchor = null;
            }
            anchor.setCanModifyAnchor(canModifyAnchor);
        }
        commerceModelLJIIJ.setAnchor(anchor);
        this.d = commerceModelLJIIJ;
        C16YZ publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer != null) {
            publishExtensionDataContainer.setCommerceModel(LJIILL());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPublishData, extensionMisc.publishExtensionDataContainer is ");
        sb.append(getExtensionMisc().getPublishExtensionDataContainer());
        sb.append("type=");
        if (anchorTransData != null) {
            numValueOf = Integer.valueOf(anchorTransData.getBusinessType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", content=");
        if (anchorTransData != null) {
            anchorContent = anchorTransData.getAnchorContent();
        }
        sb.append(anchorContent);
        ALog.i("EcomAnchorInfo", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(com.ss.android.ugc.aweme.services.publish.AnchorTransData r13) {
        /*
            r12 = this;
            com.ss.android.ugc.aweme.services.publish.ExtensionMisc r0 = r12.getExtensionMisc()
            if (r0 == 0) goto Lfb
            com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate r0 = r0.getModelDelegate()
            if (r0 == 0) goto Lfb
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r5 = r0.getEditModel()
            if (r5 == 0) goto Lfb
            java.lang.String r7 = "lv"
            java.lang.String r3 = "aw7c4z4ej0o3efzd"
            boolean r2 = LIZLLL(r5, r7, r3)
            java.lang.String r6 = "retouch"
            java.lang.String r1 = "awbojmysanphc8b0"
            boolean r0 = LIZLLL(r5, r6, r1)
            if (r2 != 0) goto L27
            if (r0 != 0) goto L27
            return
        L27:
            r4 = 0
            if (r13 == 0) goto L107
            java.lang.String r0 = r13.getId()
        L2e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r3 = 1
            r11 = 0
            if (r0 != 0) goto L105
            if (r13 == 0) goto L102
            java.lang.String r0 = r13.getId()
        L3c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L105
            r1 = 0
            com.ss.android.ugc.aweme.services.IExternalService$Companion r10 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r10, r4, r3, r4)
            com.ss.android.ugc.aweme.services.video.IAVPublishService r0 = r0.publishService()
            java.lang.String r9 = r0.getSDKShareClientKey(r5)
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r10, r4, r3, r4)
            com.ss.android.ugc.aweme.services.video.IAVPublishService r0 = r0.publishService()
            java.lang.String r8 = r0.getSourceInfo(r5)
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r10, r4, r3, r4)
            com.ss.android.ugc.aweme.services.video.IAVPublishService r0 = r0.publishService()
            java.lang.String r2 = r0.getProductFromSourceInfo(r5)
            if (r8 == 0) goto Lc5
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r10, r4, r3, r4)
            com.ss.android.ugc.aweme.services.video.IVegaCacheManager r0 = r0.vegaCacheManager()
            kotlin.Pair r0 = r0.getVegaAnchorCacheInfo(r9, r8)
            java.lang.Object r8 = r0.getSecond()
            com.ss.android.ugc.aweme.services.video.IVegaCacheManager$VegaAnchorInfo r8 = (com.ss.android.ugc.aweme.services.video.IVegaCacheManager.VegaAnchorInfo) r8
            if (r8 == 0) goto Lc5
            java.lang.String r0 = r8.getId()
            if (r0 == 0) goto Lc5
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto Lc5
            if (r13 == 0) goto Lc4
            java.lang.String r0 = r13.getId()
            if (r0 == 0) goto Lc4
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto Lc4
            if (r13 == 0) goto L100
            java.lang.String r1 = r13.getId()
        L9f:
            java.lang.String r0 = r8.getId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc4
            if (r13 == 0) goto Lc4
            int r1 = r13.getBusinessType()
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType r0 = com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType.OPEN_PLATFORM_ANCHOR
            int r0 = r0.getTYPE()
            if (r1 != r0) goto Lc4
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
            if (r0 != 0) goto Lc3
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
            if (r0 == 0) goto Lc4
        Lc3:
            r11 = 1
        Lc4:
            r1 = r11
        Lc5:
            com.ss.android.ugc.aweme.services.IExternalService$Companion r9 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r9, r4, r3, r4)
            com.ss.android.ugc.aweme.services.video.IAVPublishService r8 = r0.publishService()
            r7 = r1 ^ 1
            if (r13 == 0) goto Lfe
            java.lang.String r6 = r13.getId()
        Ld7:
            com.ss.android.ugc.aweme.services.publish.ExtensionMisc r0 = r12.getExtensionMisc()
            com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate r0 = r0.getModelDelegate()
            if (r0 == 0) goto Lfc
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = r0.getEditModel()
            if (r0 == 0) goto Lfc
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r2 = r0.getEditReportModel()
        Leb:
            com.ss.android.ugc.aweme.services.publish.anchor.VegaAnchorDeleteReason r0 = com.ss.android.ugc.aweme.services.publish.anchor.VegaAnchorDeleteReason.OTHER
            r8.trackVegaAnchor(r7, r6, r2, r0)
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r9, r4, r3, r4)
            com.ss.android.ugc.aweme.services.video.IAVPublishService r0 = r0.publishService()
            r0.setShowAnchorInSourceInfo(r5, r1)
        Lfb:
            return
        Lfc:
            r2 = r4
            goto Leb
        Lfe:
            r6 = r4
            goto Ld7
        L100:
            r1 = r4
            goto L9f
        L102:
            r0 = r4
            goto L3c
        L105:
            r1 = 1
            goto Lc5
        L107:
            r0 = r4
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension.LJJJIL(com.ss.android.ugc.aweme.services.publish.AnchorTransData):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAsyncAnchor(X.C16YH r9) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension.onAsyncAnchor(X.16YH):void");
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    public final void LJJ(Function0<Unit> function0) {
        String str;
        MutableLiveData<PoiStruct> selectPoi;
        PoiStruct value;
        CharSequence text;
        Drawable drawable;
        Drawable drawable2;
        CharSequence text2;
        Context context = LJIILLIIL().getContext();
        if (context == null) {
            return;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        builder.header(new BasicPanelDefaultHeader(context, new ACListenerS16S0200000_2(this, objectRef, 1070), "", false, false, 24, null));
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(context, 0);
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(context, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
        ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(this, objectRef, 1071);
        ACListenerS4S0300000_2 aCListenerS4S0300000_2 = new ACListenerS4S0300000_2(this, function0, objectRef, 150);
        duxInfoPanelDoubleBtnActionView.configLeftBtn("再想想", aCListenerS16S0200000_2);
        duxInfoPanelDoubleBtnActionView.configRightBtn("添加标签", aCListenerS4S0300000_2);
        duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d289d, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tsv);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zw__res_0x7f0aa8c0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f084c86);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.tsw);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(0.6f);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.tss);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setAlpha(0.6f);
            }
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f084c87);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.zxa);
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            }
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tss);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tsw);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zxa);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zw_);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zw__res_0x7f0aa8be);
        Activity activity2 = (Activity) context;
        View viewFindViewById = activity2.findViewById(R.id.zw__res_0x7f0aa8c1);
        if (viewFindViewById != null) {
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.upc);
            ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.upg);
            if (textView4 != null && (text2 = textView4.getText()) != null) {
                textView3.setText(text2);
            }
            if (imageView3 != null && (drawable2 = imageView3.getDrawable()) != null) {
                imageView2.setImageDrawable(drawable2);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
            }
        }
        View viewFindViewById2 = activity2.findViewById(R.id.t39);
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById2, R.id.upc);
        ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById2, R.id.upg);
        if (imageView4 != null && (drawable = imageView4.getDrawable()) != null) {
            imageView.setImageDrawable(drawable);
        }
        if (textView5 != null && (text = textView5.getText()) != null) {
            textView2.setText(text);
        }
        Intrinsics.checkNotNull(viewInflate);
        duxInfoPanelView.E1(viewInflate, new ViewGroup.MarginLayoutParams(-1, -2));
        Boolean value2 = getExtensionMisc().getExtensionDataRepo().isPoiListAdd().getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value2, bool)) {
            str = "地点清单";
        } else if (Intrinsics.areEqual(getExtensionMisc().getExtensionDataRepo().isPoiGoodsAdd().getValue(), bool)) {
            str = "团购";
        } else if (Intrinsics.areEqual(getExtensionMisc().getExtensionDataRepo().isPoiAdd().getValue(), bool) && (selectPoi = getExtensionMisc().getExtensionDataRepo().getSelectPoi()) != null && (value = selectPoi.getValue()) != null && value.isCommerceIntention) {
            str = "门店";
        } else {
            str = "定位";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("添加标签会自动取消");
        sb.append(str);
        duxInfoPanelView.setTitle(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("无法同时添加「");
        sb2.append(str);
        sb2.append("」和「标签」");
        duxInfoPanelView.setDesc(StringBuilderCache.release(sb2));
        builder.content(duxInfoPanelView);
        builder.allowHeaderFloating(true);
        DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.16YY
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
                eventMapBuilderNewBuilder.appendParam("enter_method", "click_label");
                eventMapBuilderNewBuilder.appendParam("user_type", this.a.getExtensionMisc().getExtensionDataRepo().getPoiUserType().getValue());
                eventMapBuilderNewBuilder.appendParam("creation_id", this.a.getExtensionMisc().getMobParam().getCreationId());
                eventMapBuilderNewBuilder.appendParam("toast_type", "cancel_poi");
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("show_guide_change_poi_tag_toast", mapBuilder);
            }
        };
        builder.getClass();
        builder.LJIIZILJ = onShowListener;
        builder.LJJIIZ = new ACListenerS16S0200000_2(this, objectRef, 1072);
        builder.LJIIJ = new ALambdaS873S0100000_42(this, 579);
        builder.LIZ(new C1EDE() { // from class: X.16Zb
            @Override // X.C1EDE
            public final void LIZJ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.C1EDE
            public final void LIZLLL(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i == 5) {
                    this.a.LJJIJIIJI("quit");
                }
            }
        });
        ?? Build = builder.build();
        objectRef.element = Build;
        Build.show(((FragmentActivity) context).getSupportFragmentManager(), "");
    }

    public static boolean LIZJ(BaseShortVideoContext baseShortVideoContext, String str) {
        return Intrinsics.areEqual(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().getProductFromSourceInfo(baseShortVideoContext), str);
    }

    public static void LJJIIJ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.putOpt(next, jSONObject2.opt(next));
            }
        }
    }

    public static void LJIJ(AVPublishContentType aVPublishContentType, ExtensionMisc extensionMisc) {
        int i;
        List<Triple<String, String, String>> arrayList;
        if (PublishShootPositionAutoFillExp.LIZIZ) {
            String str = C14XN.d;
            if (aVPublishContentType == AVPublishContentType.Image) {
                i = 2;
            } else {
                i = -1;
            }
            C14XN.e = i;
            String creationId = extensionMisc.getMobParam().getCreationId();
            if (creationId == null) {
                creationId = "";
            }
            C14XN.d = creationId;
            IPublishService.IPublishDataContainer publishDataContainer = extensionMisc.getPublishDataContainer();
            if (publishDataContainer == null || (arrayList = publishDataContainer.getImageInfo()) == null) {
                arrayList = new ArrayList<>();
            }
            C14XN.f = arrayList;
        }
    }

    public final boolean LJ(Integer num, boolean z) {
        InterfaceC20837316Zc interfaceC20837316Zc;
        if ((num != null && num.intValue() == 6) || !shouldShowAnchorExtension() || (interfaceC20837316Zc = (InterfaceC20837316Zc) this.x.getValue()) == null) {
            return false;
        }
        AnchorPublishScene anchorPublishScene = AnchorPublishScene.GeneralAnchor;
        boolean zLIZIZ = interfaceC20837316Zc.LIZIZ(anchorPublishScene);
        if (!zLIZIZ && z) {
            interfaceC20837316Zc.LIZJ(anchorPublishScene);
        }
        return zLIZIZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0082, code lost:
    
        if (com.ss.android.ugc.aweme.shortvideo.ui.PublishPageCameraPosition.LIZ() != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C16ZU LIZIZ(java.util.List<com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct> r6, com.ss.android.ugc.aweme.services.publish.AnchorTransData r7) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.services.IExternalService$Companion r2 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r3 = 0
            r4 = 1
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r2, r3, r4, r3)
            com.ss.android.ugc.aweme.services.external.IABTestService r1 = r0.abTestService()
            com.ss.android.ugc.aweme.services.publish.AVPublishContentType r0 = r5.LJIILIIL()
            boolean r0 = r1.isAnchorsStandardizationUIOptOpen(r0)
            if (r0 != 0) goto L28
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r2, r3, r4, r3)
            com.ss.android.ugc.aweme.services.external.IABTestService r1 = r0.abTestService()
            com.ss.android.ugc.aweme.services.publish.AVPublishContentType r0 = r5.LJIILIIL()
            boolean r0 = r1.isAnchorPanelForceShowExtraAnchor(r0)
            if (r0 == 0) goto L85
        L28:
            if (r7 == 0) goto L85
            boolean r0 = r6 instanceof java.util.Collection
            if (r0 == 0) goto L4c
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L4c
        L37:
            X.16ZU r4 = new X.16ZU
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = X.C16ZA.LIZ(r7)
            com.ss.android.ugc.aweme.services.publish.ExtensionMisc r2 = r5.getExtensionMisc()
            kotlin.jvm.internal.ALambdaS926S0100000_42 r1 = new kotlin.jvm.internal.ALambdaS926S0100000_42
            r0 = 485(0x1e5, float:6.8E-43)
            r1.<init>(r5, r0)
            r4.<init>(r7, r3, r2, r1)
            return r4
        L4c:
            java.util.Iterator r2 = r6.iterator()
        L50:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct r0 = (com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct) r0
            int r1 = r0.getType()
            int r0 = r7.getBusinessType()
            if (r1 != r0) goto L50
            int r1 = r7.getBusinessType()
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType r0 = com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType.KESONG_SHOOT_POSITION_ANCHOR
            int r0 = r0.getTYPE()
            if (r1 != r0) goto L85
            java.lang.Integer r0 = r7.getSource()
            if (r0 == 0) goto L7e
            int r0 = r0.intValue()
            if (r0 == r4) goto L85
        L7e:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.ui.PublishPageCameraPosition.LIZ()
            if (r0 == 0) goto L85
            goto L37
        L85:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension.LIZIZ(java.util.List, com.ss.android.ugc.aweme.services.publish.AnchorTransData):X.16ZU");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
    
        if (r10.optBoolean("deletable", true) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r12.getCanModifyAnchor(), java.lang.Boolean.TRUE) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a2, code lost:
    
        if (r2.optBoolean("undeletable", false) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a4, code lost:
    
        r1 = X.C19283410Pl.LIZ;
        r0 = LJIILJJIL();
        r1.getClass();
        X.C19283410Pl.LIZ(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b0, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.ss.android.ugc.aweme.services.publish.AnchorTransData r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension.LJI(com.ss.android.ugc.aweme.services.publish.AnchorTransData, boolean):void");
    }

    public final void LJJIIJZLJL(AnchorTransData anchorTransData, boolean z) {
        String uid;
        String str;
        BaseShortVideoContext editModel;
        EditReportModel editReportModel;
        String contentSource;
        VegaAnchorDeleteReason vegaAnchorDeleteReason;
        BaseShortVideoContext editModel2;
        Map<String, String> eventParams;
        boolean z2;
        CommerceModel commerceModel;
        Anchor anchor;
        String id;
        AnchorPanel anchorPanel;
        if (z) {
            List<AnchorPublishStruct> listLJIIIZ = LJIIIZ();
            if (listLJIIIZ == null) {
                listLJIIIZ = CollectionsKt__CollectionsKt.emptyList();
            }
            C16ZU c16zuLIZIZ = LIZIZ(listLJIIIZ, anchorTransData);
            if (c16zuLIZIZ != null && (anchorPanel = this.p) != null) {
                anchorPanel.tryAddExtraAnchor(c16zuLIZIZ);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        User curUser = AccountProxyService.userService().getCurUser();
        String str2 = "";
        if (curUser == null || (uid = curUser.getUid()) == null) {
            uid = "";
        }
        linkedHashMap.put("author_id", uid);
        String shootWay = getExtensionMisc().getMobParam().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        linkedHashMap.put("shoot_way", shootWay);
        String creationId = getExtensionMisc().getMobParam().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        linkedHashMap.put("creation_id", creationId);
        C16YZ publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer != null && (commerceModel = publishExtensionDataContainer.getCommerceModel()) != null && (anchor = commerceModel.getAnchor()) != null && (id = anchor.getId()) != null) {
            str2 = id;
        }
        linkedHashMap.put("label_id", str2);
        linkedHashMap.put("business_type", String.valueOf(anchorTransData.getBusinessType()));
        linkedHashMap.put("by_user", String.valueOf(ObjectExtKt.toInt(z)));
        if (anchorTransData.getBusinessType() == AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()) {
            linkedHashMap.putAll(C16Z1.LIZ(anchorTransData.getAnchorContent()));
            String creationId2 = getExtensionMisc().getMobParam().getCreationId();
            if (LJIILIIL() == AVPublishContentType.EditAweme) {
                z2 = true;
            } else {
                z2 = false;
            }
            C16Z1.LJIIIZ("label_delete", creationId2, linkedHashMap, z2, true);
        }
        if (Intrinsics.areEqual(anchorTransData.getId(), "aw7c4z4ej0o3efzd") || Intrinsics.areEqual(anchorTransData.getId(), "awbojmysanphc8b0") || Intrinsics.areEqual(anchorTransData.getId(), "awtevpmmurz2w6kh")) {
            String id2 = anchorTransData.getId();
            if (Intrinsics.areEqual(id2, "aw7c4z4ej0o3efzd")) {
                str = "lv";
            } else if (Intrinsics.areEqual(id2, "awtevpmmurz2w6kh")) {
                str = "dreamina";
            } else {
                str = "retouch";
            }
            linkedHashMap.put("anchor_type", str);
            linkedHashMap.put("label_type", "third_party");
            linkedHashMap.put("content_type", getExtensionMisc().getContentType());
            IExtensionEditModelDelegate modelDelegate = getExtensionMisc().getModelDelegate();
            if (modelDelegate != null && (editModel = modelDelegate.getEditModel()) != null && (editReportModel = editModel.getEditReportModel()) != null && (contentSource = editReportModel.getContentSource()) != null) {
                linkedHashMap.put("content_source", contentSource);
            }
            linkedHashMap.put("enter_from", "video_post_page");
        }
        if (LiveHighLightStickerConfig.LIZ() && ((Intrinsics.areEqual(anchorTransData.getFrom(), "live_high_light") || anchorTransData.getBusinessType() == AnchorBusinessType.LIVE_HIGH_LIGHT.getTYPE()) && (eventParams = anchorTransData.getEventParams()) != null)) {
            for (Map.Entry<String, String> entry : eventParams.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_label", (Map<String, String>) MapsKt__MapsKt.toMap(linkedHashMap), "com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension", "com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension", "deleteLabelMob", "(Lcom/ss/android/ugc/aweme/services/publish/AnchorTransData;Z)V", "0");
        mobDelete(Integer.valueOf(anchorTransData.getBusinessType()));
        LJII(getExtensionMisc());
        EditReportModel editReportModel2 = null;
        IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
        String id3 = anchorTransData.getId();
        IExtensionEditModelDelegate modelDelegate2 = getExtensionMisc().getModelDelegate();
        if (modelDelegate2 != null && (editModel2 = modelDelegate2.getEditModel()) != null) {
            editReportModel2 = editModel2.getEditReportModel();
        }
        if (z) {
            vegaAnchorDeleteReason = VegaAnchorDeleteReason.BY_USER;
        } else {
            vegaAnchorDeleteReason = VegaAnchorDeleteReason.OTHER;
        }
        iAVPublishServicePublishService.trackVegaAnchor(true, id3, editReportModel2, vegaAnchorDeleteReason);
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteAnchor: businessType=");
        sb.append(anchorTransData.getBusinessType());
        sb.append(",byUser=");
        sb.append(z);
        ToolsLogUtil.i(c0ghi, "AnchorPublishExtension", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("deleteAnchor: ");
        sb2.append(anchorTransData.getBusinessType());
        ALog.d("AnchorPublishExtension", StringBuilderCache.release(sb2));
    }

    public static boolean LIZLLL(BaseShortVideoContext baseShortVideoContext, String str, String str2) {
        Pair pair;
        IExternalService.Companion companion = IExternalService.Companion;
        if (!IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().vegaUseNewImplement()) {
            Boolean bool = Boolean.FALSE;
            pair = new Pair(bool, bool);
        } else {
            String sDKShareClientKey = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().getSDKShareClientKey(baseShortVideoContext);
            if (sDKShareClientKey != null && !StringsKt__StringsKt.isBlank(sDKShareClientKey)) {
                pair = new Pair(Boolean.TRUE, Boolean.valueOf(Intrinsics.areEqual(sDKShareClientKey, str2)));
            } else {
                Boolean bool2 = Boolean.FALSE;
                pair = new Pair(bool2, bool2);
            }
        }
        if (((Boolean) pair.getFirst()).booleanValue()) {
            return ((Boolean) pair.getSecond()).booleanValue();
        }
        return LIZJ(baseShortVideoContext, str);
    }

    public final void LJIIIIZZ(ExtensionMisc extensionMisc, AVPublishContentType aVPublishContentType, AnchorClickSource anchorClickSource) {
        this.s = anchorClickSource;
        AnchorPanel anchorPanel = this.p;
        if (anchorPanel != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(anchorPanel);
        }
        if (AnchorDotAck.LIZIZ()) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", "video_post_page");
            eventMapBuilder.appendParam("position", "add_label");
            eventMapBuilder.appendParam("label_business_type", AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("life_publish_reddot_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension", "com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension", "doselectedAggregateAnchorOnClickListener", "(Lcom/ss/android/ugc/aweme/services/publish/ExtensionMisc;Lcom/ss/android/ugc/aweme/services/publish/AVPublishContentType;Lcom/ss/android/ugc/aweme/shortvideo/ui/AnchorPublishExtension$AnchorClickSource;)V", "0");
            LJIILLIIL().LIZ(false);
        }
        List<AnchorPublishStruct> listLJIIIZ = LJIIIZ();
        Object obj = null;
        if (listLJIIIZ != null) {
            Iterator<T> it = listLJIIIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()) {
                    if (next != null) {
                        C16Z1.LJIIIIZZ(extensionMisc, aVPublishContentType, "multi");
                    }
                }
            }
        }
        List<AnchorPublishStruct> listLJIIIZ2 = LJIIIZ();
        if (listLJIIIZ2 != null) {
            Iterator<T> it2 = listLJIIIZ2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((AnchorPublishStruct) next2).getType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
                    obj = next2;
                    break;
                }
            }
            AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) obj;
            if (anchorPublishStruct != null) {
                C207688168t c207688168t = new C207688168t("should_show_label_entrance");
                c207688168t.LJFF(C1499200p0V.LIZ(anchorPublishStruct, "label_panel"));
                c207688168t.LIZJ();
            }
        }
    }

    public final void LJJIZ(String str, String str2, String str3, String str4, UrlModel urlModel, Boolean bool) {
        if (str3 == null || StringsKt__StringsKt.isBlank(str3) || Intrinsics.areEqual(str3, str2)) {
            return;
        }
        AnchorUpdater updateAnchor = getExtensionMisc().getExtensionDataRepo().getUpdateAnchor();
        AnchorTransData anchorTransData = new AnchorTransData(str, AnchorBusinessType.OPEN_PLATFORM_ANCHOR.getTYPE(), "", str4, "", 4, str3, urlModel, null);
        anchorTransData.setSilentAdd(bool);
        updateAnchor.setValue(anchorTransData);
    }
}
