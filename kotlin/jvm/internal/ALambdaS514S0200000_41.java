package kotlin.jvm.internal;

import X.AnonymousClass1569;
import X.C0G0G;
import X.C0ITP;
import X.C14W0;
import X.C157G;
import X.C158Z;
import X.C159X;
import X.C15AV;
import X.C1666050tLc;
import X.C20437814rN;
import X.C20437914rO;
import X.C20438514rU;
import X.C20460314v0;
import X.C205139158s;
import X.C20517915Ag;
import X.C2249371CuC;
import X.C2254861D7h;
import X.C2287301EYb;
import X.C388501We;
import X.C773770UGu;
import X.C966080b8d;
import X.InterfaceC205114157t;
import android.content.Context;
import android.view.View;
import com.alibaba.gaiax.adapter.GaiaXExpression;
import com.bytedance.android.ug.Log;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.module.http.HttpCallback;
import com.bytedance.im.core.proto.Request;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.SlideContextAdapter;
import com.ss.android.ugc.aweme.homepage.cta.TopCornerEntrancePreload;
import com.ss.android.ugc.aweme.homepage.cta.ui.TopCornerEntranceNitaView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.LiveCardResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ShareLiveStateController;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2Delegate;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeCacheManager;
import com.ss.android.ugc.aweme.preload.ChainStatus;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeDetailResponse;
import com.ss.android.ugc.aweme.socialnotice.constant.NoticeSmartPreloadTriggerSource;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeSmartPreloadExp;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueStore;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;

/* loaded from: classes37.dex */
public class ALambdaS514S0200000_41 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS514S0200000_41(SlideContextAdapter slideContextAdapter, AbstractFeedAdapter abstractFeedAdapter, int i) {
        super(1);
        this.$t = i;
        this.l1 = slideContextAdapter;
        this.l0 = abstractFeedAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS514S0200000_41(TopCornerEntranceNitaView topCornerEntranceNitaView, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = topCornerEntranceNitaView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS514S0200000_41(ShareLiveStateController shareLiveStateController, ShareLiveStateController shareLiveStateController2, Function1<? super C2249371CuC, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = shareLiveStateController;
        this.l0 = shareLiveStateController2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS514S0200000_41(JSONArray jSONArray, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONArray;
        this.l0 = obj;
    }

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            default:
                return null;
        }
    }

    public final C14W0 invoke$0(String str) {
        return ((ALambdaS44S1101000_41) this.l1).invoke$0(str, C0ITP.LIZ((Function0) this.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS514S0200000_41 aLambdaS514S0200000_41, Object obj) {
        return aLambdaS514S0200000_41.invoke$0((String) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS514S0200000_41 aLambdaS514S0200000_41, Object obj) {
        C15AV setState = (C15AV) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List list = (List) aLambdaS514S0200000_41.l1;
        int i = ((Ref.IntRef) aLambdaS514S0200000_41.l0).element;
        setState.getClass();
        return new C15AV(list, i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS514S0200000_41 aLambdaS514S0200000_41, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ITaskRunnable) aLambdaS514S0200000_41.l0).LJLJLLL();
        } else {
            ((Function1) aLambdaS514S0200000_41.l1).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS514S0200000_41 aLambdaS514S0200000_41, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((GeneralNoticeCacheManager) aLambdaS514S0200000_41.l1).LIZJ().LIZIZ((List) aLambdaS514S0200000_41.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS514S0200000_41 aLambdaS514S0200000_41, Object obj) {
        if (obj != null && (obj instanceof GaiaXExpression)) {
            ((JSONArray) aLambdaS514S0200000_41.l1).put(((GaiaXExpression) obj).desireData(aLambdaS514S0200000_41.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS514S0200000_41 aLambdaS514S0200000_41, Object obj) {
        Throwable throwable;
        Exception exc;
        IMError iMError = (IMError) obj;
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendHttp failed: ");
        sb.append(((C20438514rU) aLambdaS514S0200000_41.l1).LIZ);
        sb.append(", ");
        sb.append(iMError);
        c20437914rO.LIZIZ("SDKBridge", StringBuilderCache.release(sb));
        HttpCallback httpCallback = (HttpCallback) aLambdaS514S0200000_41.l0;
        if (httpCallback != null) {
            Throwable throwable2 = null;
            if (iMError != null) {
                throwable = iMError.getThrowable();
            } else {
                throwable = null;
            }
            if (!(throwable instanceof Exception) || (exc = (Exception) throwable) == null) {
                if (iMError != null) {
                    throwable2 = iMError.getThrowable();
                }
                exc = new Exception(throwable2);
            }
            httpCallback.onFailure(exc, "", "", -1000);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS514S0200000_41 aLambdaS514S0200000_41, Object obj) {
        VerticalViewPager verticalViewPager;
        int iIntValue = ((Number) obj).intValue();
        View view = ((SlideContextAdapter) aLambdaS514S0200000_41.l1).LIZ.K;
        if (view instanceof VerticalViewPager) {
            verticalViewPager = (VerticalViewPager) view;
        } else {
            verticalViewPager = null;
        }
        if (verticalViewPager != null && verticalViewPager.getScrollState() != 0) {
            return ChainStatus.BLOCK;
        }
        C2287301EYb c2287301EYbLJJLIIIJL = ((AbstractFeedAdapter) aLambdaS514S0200000_41.l0).LJJLIIIJL();
        if (iIntValue >= 0) {
            if (iIntValue < c2287301EYbLJJLIIIJL.LIZIZ.length && (!r1[iIntValue].isEmpty())) {
                return ChainStatus.BLOCK;
            }
        } else {
            c2287301EYbLJJLIIIJL.getClass();
        }
        return ChainStatus.PASS;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS514S0200000_41 aLambdaS514S0200000_41, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C2287301EYb c2287301EYbLJJLIIIJL = ((AbstractFeedAdapter) aLambdaS514S0200000_41.l0).LJJLIIIJL();
        if (iIntValue >= 0) {
            if (iIntValue < c2287301EYbLJJLIIIJL.LIZIZ.length && (!r1[iIntValue].isEmpty())) {
                return ChainStatus.BLOCK;
            }
        } else {
            c2287301EYbLJJLIIIJL.getClass();
        }
        if (C1666050tLc.LIZ(((SlideContextAdapter) aLambdaS514S0200000_41.l1).LIZ, -1) == iIntValue) {
            return ChainStatus.BLOCK;
        }
        List<View> list = ((AbstractFeedAdapter) aLambdaS514S0200000_41.l0).LJJLIIIJL().LJIIJ.get(iIntValue);
        if (list != null && !list.isEmpty()) {
            return ChainStatus.IGNORE;
        }
        return ChainStatus.PASS;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS514S0200000_41 aLambdaS514S0200000_41, Object obj) {
        C966080b8d entrance = (C966080b8d) obj;
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        String strLIZ = entrance.LIZ();
        if (strLIZ != null) {
            Map map = (Map) ((TopCornerEntranceNitaView) aLambdaS514S0200000_41.l1).a.getValue();
            Context context = (Context) aLambdaS514S0200000_41.l0;
            Intrinsics.checkNotNullParameter(context, "context");
            C2254861D7h c2254861D7h = new C2254861D7h(context);
            C20517915Ag c20517915Ag = TopCornerEntrancePreload.LIZIZ.get(strLIZ);
            if (c20517915Ag != null || (c20517915Ag = TopCornerEntrancePreload.LIZ.get(strLIZ)) != null) {
                c2254861D7h.bindEntrance(c20517915Ag);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append(": bind preload");
                Log.i("TopCornerEntranceNitaView", StringBuilderCache.release(sb));
            }
            map.put(strLIZ, c2254861D7h);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS514S0200000_41 aLambdaS514S0200000_41, Object obj) {
        String roomSecOwnerId;
        C388501We c388501WeLJJLIIIJLJLI;
        Map<String, C2249371CuC> mapLIZ;
        LiveCardResponse liveCardResponse = (LiveCardResponse) obj;
        ILiveContent iLiveContent = ((ShareLiveStateController) aLambdaS514S0200000_41.l1).c;
        C2249371CuC c2249371CuC = null;
        if (iLiveContent != null) {
            roomSecOwnerId = iLiveContent.getRoomSecOwnerId();
        } else {
            roomSecOwnerId = null;
        }
        Intrinsics.checkNotNull(roomSecOwnerId);
        if (liveCardResponse != null && (c388501WeLJJLIIIJLJLI = liveCardResponse.LJJLIIIJLJLI()) != null && (mapLIZ = c388501WeLJJLIIIJLJLI.LIZ()) != null) {
            c2249371CuC = mapLIZ.get(roomSecOwnerId);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchBenefitRoomInfo success, newRoomBenefit=");
        sb.append(c2249371CuC);
        IMLog.i(StringBuilderCache.release(sb));
        ((Function1) aLambdaS514S0200000_41.l0).invoke(c2249371CuC);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS514S0200000_41 aLambdaS514S0200000_41, Object obj) {
        int iIntValue;
        NoticeDetailResponse noticeDetailResponse = (NoticeDetailResponse) obj;
        IMLog2Delegate delegate = IMLog2.INSTANCE.getDelegate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detail api receive:");
        sb.append(noticeDetailResponse);
        String strRelease = StringBuilderCache.release(sb);
        delegate.getClass();
        IMLog2Delegate.LIZ(strRelease, null);
        List<BaseNotice> listLJJLIIIJLJLI = noticeDetailResponse.LJJLIIIJLJLI();
        boolean z = false;
        if (listLJJLIIIJLJLI != null) {
            Map map = (Map) aLambdaS514S0200000_41.l0;
            SocialNoticeHandler socialNoticeHandler = (SocialNoticeHandler) aLambdaS514S0200000_41.l1;
            for (BaseNotice baseNotice : listLJJLIIIJLJLI) {
                C0G0G c0g0g = (C0G0G) map.get(baseNotice.getNid());
                if (c0g0g == null) {
                    IMLog2Delegate delegate2 = IMLog2.INSTANCE.getDelegate();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("noticeDetailReqModel is null，notice:");
                    sb2.append(baseNotice);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    delegate2.getClass();
                    IMLog2Delegate.LIZ(strRelease2, null);
                } else {
                    Integer num = c0g0g.LIZJ;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    InteractiveGroupValueStore.LIZ.getClass();
                    if (InteractiveGroupValueStore.LIZIZ(iIntValue)) {
                        z = true;
                    } else {
                        C158Z.LIZIZ.LJIILLIIL(iIntValue, baseNotice);
                        socialNoticeHandler.getClass();
                        if (NoticeSmartPreloadExp.LIZ() && iIntValue == NoticeConstantsHelper.LJII()) {
                            InterfaceC205114157t interfaceC205114157tLJI = C205139158s.LIZIZ.LJI();
                            interfaceC205114157tLJI.LIZ(baseNotice, Integer.valueOf(iIntValue));
                            interfaceC205114157tLJI.LIZIZ(NoticeSmartPreloadTriggerSource.SOURCE_RECEIVE_NEW_IN_MESSAGE.getSource(), baseNotice, Integer.valueOf(iIntValue), "homepage_notification");
                        }
                    }
                }
            }
            if (z) {
                EventBusWrapper.post(new C157G());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS514S0200000_41 aLambdaS514S0200000_41, Object obj) {
        int iIntValue;
        NoticeDetailResponse noticeDetailResponse = (NoticeDetailResponse) obj;
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detail api receive:");
        sb.append(noticeDetailResponse);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        List<BaseNotice> listLJJLIIIJLJLI = noticeDetailResponse.LJJLIIIJLJLI();
        boolean z = false;
        if (listLJJLIIIJLJLI != null) {
            Map map = (Map) aLambdaS514S0200000_41.l0;
            C773770UGu c773770UGu = (C773770UGu) aLambdaS514S0200000_41.l1;
            for (BaseNotice baseNotice : listLJJLIIIJLJLI) {
                C0G0G c0g0g = (C0G0G) map.get(baseNotice.getNid());
                if (c0g0g == null) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.UNREAD;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("noticeDetailReqModel is null，notice:");
                    sb2.append(baseNotice);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                } else {
                    Integer num = c0g0g.LIZJ;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (platformAbility.getSocialNotice().LJJLIL(iIntValue)) {
                        platformAbility.getSocialNotice().LJJZ();
                        z = true;
                    } else {
                        AnonymousClass1569.LIZJ(baseNotice, iIntValue, null, null);
                        c773770UGu.getClass();
                        platformAbility.getSocialNotice().LJLIL(iIntValue, baseNotice);
                    }
                }
            }
            if (z) {
                EventBusWrapper.post(new C157G());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS514S0200000_41(AbstractFeedAdapter abstractFeedAdapter, SlideContextAdapter slideContextAdapter, int i) {
        super(1);
        this.$t = i;
        this.l0 = abstractFeedAdapter;
        this.l1 = slideContextAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS514S0200000_41(Map map, Map<String, C0G0G> map2, C773770UGu c773770UGu) {
        super(1);
        this.$t = c773770UGu;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS514S0200000_41(Map map, Map<String, C0G0G> map2, SocialNoticeHandler socialNoticeHandler) {
        super(1);
        this.$t = socialNoticeHandler;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS514S0200000_41(ITaskRunnable iTaskRunnable, ITaskRunnable<Unit> iTaskRunnable2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = iTaskRunnable;
        this.l1 = iTaskRunnable2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS514S0200000_41(ALambdaS44S1101000_41 aLambdaS44S1101000_41, Function0 function0, int i) {
        super(1);
        this.$t = i;
        this.l1 = aLambdaS44S1101000_41;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS514S0200000_41(C20438514rU c20438514rU, C20438514rU<Request> c20438514rU2, HttpCallback httpCallback) {
        super(1);
        this.$t = httpCallback;
        this.l1 = c20438514rU;
        this.l0 = c20438514rU2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS514S0200000_41(List list, List<C159X> list2, Ref.IntRef intRef) {
        super(1);
        this.$t = intRef;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS514S0200000_41(GeneralNoticeCacheManager generalNoticeCacheManager, GeneralNoticeCacheManager generalNoticeCacheManager2, List<C20460314v0> list) {
        super(1);
        this.$t = list;
        this.l1 = generalNoticeCacheManager;
        this.l0 = generalNoticeCacheManager2;
    }
}
