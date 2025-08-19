package kotlin.jvm.internal;

import X.AbstractC327660Cm9;
import X.C0CWZ;
import X.C0CYK;
import X.C0CZO;
import X.C321160Cbf;
import X.C321700CcX;
import X.C321940Ccv;
import X.C327880CmV;
import X.C327910CmY;
import X.C332620Cu9;
import android.app.Activity;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.event.ReserveCommodityEvent;
import com.bytedance.android.ec.model.promotion.ECResultDialogContentVO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.shopping.anchorv3.repository.dto.DepositPresaleAppointResponse;
import com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView;
import com.bytedance.android.shopping.anchorv4.voavhs.head.HeadBusinessMeta;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS21S0600000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0600000_7 aLambdaS21S0600000_7, Object obj) {
        AnchorV4State it = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ConfigPageAdapterComponent configPageAdapterComponent = ((AnchorV4Fragment) aLambdaS21S0600000_7.l5).getConfigPageAdapterComponent();
        List list = (List) aLambdaS21S0600000_7.l0;
        C0CWZ c0cwz = (C0CWZ) aLambdaS21S0600000_7.l1;
        List list2 = (List) aLambdaS21S0600000_7.l2;
        List list3 = (List) aLambdaS21S0600000_7.l4;
        List list4 = (List) aLambdaS21S0600000_7.l3;
        configPageAdapterComponent.LJJIJIL(it.getShowGuessULike(), it.getShopRecommends(), it.getCollapseInfo(), c0cwz, list, list2, list3, list4, it.getInstantRevisionRecommendData());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0600000_7 aLambdaS21S0600000_7, Object obj) {
        AnchorV4State it = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AnchorV4Activity) aLambdaS21S0600000_7.l5).a4().LJIL(it.getTemplates());
        ConfigPageAdapterComponent configPageAdapterComponentA4 = ((AnchorV4Activity) aLambdaS21S0600000_7.l5).a4();
        List list = (List) aLambdaS21S0600000_7.l0;
        C0CWZ c0cwz = (C0CWZ) aLambdaS21S0600000_7.l1;
        List list2 = (List) aLambdaS21S0600000_7.l2;
        List list3 = (List) aLambdaS21S0600000_7.l4;
        List list4 = (List) aLambdaS21S0600000_7.l3;
        configPageAdapterComponentA4.LJJIJIL(it.getShowGuessULike(), it.getShopRecommends(), it.getCollapseInfo(), c0cwz, list, list2, list3, list4, it.getInstantRevisionRecommendData());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S0600000_7 aLambdaS21S0600000_7, Object obj) {
        String str;
        List<Integer> listListOf;
        List<String> specIdList;
        Object objFirstOrNull;
        String[] selectSkuKeys;
        String[] selectSkuKeys2;
        Iterator it = ((List) aLambdaS21S0600000_7.l2).iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = -1;
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(((C321160Cbf) it.next()).LIZIZ, "8")) {
                if (i2 != -1) {
                    int size = 0;
                    for (int i4 = 0; i4 < i2; i4++) {
                        size += ((C321160Cbf) ((List) aLambdaS21S0600000_7.l2).get(i4)).LIZJ.size();
                    }
                    SkuRestoreState skuRestoreState = ((AnchorV4VM) aLambdaS21S0600000_7.l0).k;
                    if (skuRestoreState != null && (selectSkuKeys2 = skuRestoreState.getSelectSkuKeys()) != null) {
                        str = (String) ArraysKt___ArraysKt.firstOrNull(selectSkuKeys2);
                    } else {
                        str = null;
                    }
                    if (str != null && str.length() != 0) {
                        HeadBusinessMeta headBusinessMeta = (HeadBusinessMeta) aLambdaS21S0600000_7.l1;
                        if (headBusinessMeta != null && (specIdList = headBusinessMeta.getSpecIdList()) != null) {
                            AnchorV4VM anchorV4VM = (AnchorV4VM) aLambdaS21S0600000_7.l0;
                            Iterator<String> it2 = specIdList.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                String next = it2.next();
                                SkuRestoreState skuRestoreState2 = anchorV4VM.k;
                                if (skuRestoreState2 != null && (selectSkuKeys = skuRestoreState2.getSelectSkuKeys()) != null) {
                                    objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(selectSkuKeys);
                                } else {
                                    objFirstOrNull = null;
                                }
                                if (Intrinsics.areEqual(next, objFirstOrNull)) {
                                    i3 = i;
                                    break;
                                }
                                i++;
                            }
                            ((Function1) aLambdaS21S0600000_7.l3).invoke(Integer.valueOf(i3));
                        }
                        ((C321940Ccv) aLambdaS21S0600000_7.l4).LJIILIIL(size);
                    } else {
                        ((Function1) aLambdaS21S0600000_7.l3).invoke(null);
                        C321700CcX c321700CcX = ((AnchorV4HeadView) aLambdaS21S0600000_7.l5).getSlidesAndIndicatorComponent().r;
                        if (c321700CcX == null || (listListOf = c321700CcX.getLastPosition()) == null) {
                            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 0});
                        }
                        int iIntValue = listListOf.get(0).intValue();
                        if (iIntValue < size) {
                            ((C321940Ccv) aLambdaS21S0600000_7.l4).LJIILIIL(iIntValue);
                        }
                    }
                }
            } else {
                i2++;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS21S0600000_7 aLambdaS21S0600000_7, Object obj) {
        boolean z;
        String imprId;
        String string;
        String message;
        PromotionLogPbData logPb;
        IECCommonService iECCommonService;
        DepositPresaleAppointResponse depositPresaleAppointResponse = (DepositPresaleAppointResponse) obj;
        if (depositPresaleAppointResponse != null && depositPresaleAppointResponse.getStatusCode() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                C327910CmY c327910CmY = (C327910CmY) aLambdaS21S0600000_7.l2;
                ExecuteContext executeContext = (ExecuteContext) aLambdaS21S0600000_7.l4;
                C327880CmV c327880CmV = (C327880CmV) aLambdaS21S0600000_7.l5;
                ECResultDialogContentVO appointment_result_dialog = ECSettingKeys.getAPPOINTMENT_RESULT_DIALOG();
                String str2 = c327910CmY.LIZ;
                if (str2 != null) {
                    str = str2;
                }
                EventBusWrapper.post(new ReserveCommodityEvent(str));
                if (appointment_result_dialog != null && (iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class)) != null) {
                    IECCommonService.DefaultImpls.showResultDialog$default(iECCommonService, currentActivity, appointment_result_dialog, 0, new ALambdaS532S0200000_7(c327910CmY, c327880CmV, CameraPositionSearchWaitTime.DEFAULT), null, null, new ALambdaS532S0200000_7(c327910CmY, c327880CmV, 201), 48, null);
                }
                if (executeContext != null) {
                    c327880CmV.getClass();
                    AbstractC327660Cm9.LIZIZ(executeContext, null);
                }
            }
        } else {
            ExecuteContext executeContext2 = (ExecuteContext) aLambdaS21S0600000_7.l4;
            if (executeContext2 != null) {
                AbstractC327660Cm9.LIZ((C327880CmV) aLambdaS21S0600000_7.l5, executeContext2);
            }
            C327880CmV c327880CmV2 = (C327880CmV) aLambdaS21S0600000_7.l5;
            ActionContext actionContext = (ActionContext) aLambdaS21S0600000_7.l1;
            SlcCommonAction slcCommonAction = (SlcCommonAction) aLambdaS21S0600000_7.l0;
            ActionUIContext actionUIContext = (ActionUIContext) aLambdaS21S0600000_7.l3;
            ExecuteContext executeContext3 = (ExecuteContext) aLambdaS21S0600000_7.l4;
            Pair[] pairArr = new Pair[3];
            if (depositPresaleAppointResponse == null || (logPb = depositPresaleAppointResponse.getLogPb()) == null || (imprId = logPb.getImprId()) == null) {
                imprId = "";
            }
            pairArr[0] = TuplesKt.to("custom_log_id", imprId);
            if (depositPresaleAppointResponse == null || (string = Integer.valueOf(depositPresaleAppointResponse.getStatusCode()).toString()) == null) {
                string = "";
            }
            pairArr[1] = TuplesKt.to("status_code", string);
            if (depositPresaleAppointResponse != null && (message = depositPresaleAppointResponse.getMessage()) != null) {
                str = message;
            }
            pairArr[2] = TuplesKt.to("status_message", str);
            c327880CmV2.reportActionError("request failed", actionContext, slcCommonAction, actionUIContext, executeContext3, "1004", MapsKt__MapsKt.mapOf(pairArr));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S0600000_7(AnchorV4Activity anchorV4Activity, AnchorV4Activity anchorV4Activity2, List<? extends ISlcAdapterItem> list, C0CWZ c0cwz, List<C0CYK> list2, List<C0CZO> list3, List<C332620Cu9> list4) {
        super(1);
        this.$t = list4;
        this.l5 = anchorV4Activity;
        this.l0 = anchorV4Activity2;
        this.l1 = list;
        this.l2 = c0cwz;
        this.l4 = list2;
        this.l3 = list3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S0600000_7(AnchorV4Fragment anchorV4Fragment, AnchorV4Fragment anchorV4Fragment2, List<? extends ISlcAdapterItem> list, C0CWZ c0cwz, List<C0CYK> list2, List<C0CZO> list3, List<C332620Cu9> list4) {
        super(1);
        this.$t = list4;
        this.l5 = anchorV4Fragment;
        this.l0 = anchorV4Fragment2;
        this.l1 = list;
        this.l2 = c0cwz;
        this.l4 = list2;
        this.l3 = list3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S0600000_7(List list, List<C321160Cbf> list2, AnchorV4VM anchorV4VM, Function1<? super Integer, Unit> function1, AnchorV4HeadView anchorV4HeadView, C321940Ccv c321940Ccv, HeadBusinessMeta headBusinessMeta) {
        super(1);
        this.$t = headBusinessMeta;
        this.l2 = list;
        this.l0 = list2;
        this.l3 = anchorV4VM;
        this.l5 = function1;
        this.l4 = anchorV4HeadView;
        this.l1 = c321940Ccv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0600000_7(ExecuteContext executeContext, C327880CmV c327880CmV, ActionContext actionContext, SlcCommonAction slcCommonAction, ActionUIContext actionUIContext, C327910CmY c327910CmY, int i) {
        super(1);
        this.$t = i;
        this.l4 = executeContext;
        this.l5 = c327880CmV;
        this.l1 = actionContext;
        this.l0 = slcCommonAction;
        this.l3 = actionUIContext;
        this.l2 = c327910CmY;
    }
}
