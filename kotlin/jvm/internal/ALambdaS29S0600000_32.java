package kotlin.jvm.internal;

import X.AbstractC1587520rIx;
import X.AbstractC1625090sHY;
import X.AbstractC1625410sI4;
import X.C07Y1;
import X.C07YS;
import X.C07YY;
import X.C0AE5;
import X.C0AE9;
import X.C1604150rjm;
import X.C1604610rkW;
import X.C1604630rkY;
import X.C1616760s47;
import X.C1623620sFB;
import X.C1623960sFj;
import X.C1624220sG9;
import X.C1625800sIh;
import X.C1626020sJ3;
import X.C1626410sJg;
import X.C263020ACj;
import X.C274780Aj3;
import X.C903430ZPm;
import X.InterfaceC1623880sFb;
import X.InterfaceC1623900sFd;
import X.InterfaceC1623930sFg;
import X.InterfaceC1625680sIV;
import X.InterfaceC1625850sIm;
import X.InterfaceC1626180sJJ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.messagewindow.framework.handler.BottomRightCommonCardHandler;
import com.bytedance.android.live.messagewindow.framework.process.card.InterceptShowPs;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardConstant$Position;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardInitScene;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.room.api.messagewindow.state.source.CardDataState;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.OpenAssetVideoPlayer;
import com.bytedance.android.livesdk.interactivity.enteranim.utils.EnterAnimAppLogger;
import com.bytedance.android.livesdk.interactivity.publicscreen.utils.PublicScreenStateHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public class ALambdaS29S0600000_32 extends Lambda implements Function1 {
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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S0600000_32 aLambdaS29S0600000_32, Object obj) {
        String str;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.contains("{click_area}")) {
            View.OnClickListener onClickListener = ((C1604150rjm) aLambdaS29S0600000_32.l0).LIZJ;
            if (onClickListener != null) {
                onClickListener.onClick((ViewGroup) aLambdaS29S0600000_32.l4);
            }
            OpenAssetVideoPlayer openAssetVideoPlayer = (OpenAssetVideoPlayer) aLambdaS29S0600000_32.l5;
            Context context = (Context) aLambdaS29S0600000_32.l1;
            String str2 = ((C1604610rkW) aLambdaS29S0600000_32.l3).LJI;
            C1604630rkY c1604630rkY = (C1604630rkY) aLambdaS29S0600000_32.l2;
            Map<String, String> map = c1604630rkY.LJJI;
            String str3 = c1604630rkY.LIZ;
            Intrinsics.checkNotNullExpressionValue(str3, "getUserId(...)");
            openAssetVideoPlayer.getClass();
            if (str2 != null) {
                C07Y1 c07y1 = new C07Y1(str2);
                C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
                if (map == null || (str = map.get("suit_id")) == null) {
                    str = "";
                }
                c07y1LIZLLL.LIZIZ("default_suit_id", str);
                c07y1LIZLLL.LIZIZ("request_page", "open_package");
                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
                if (iBaseLiveActionHandler != null) {
                    iBaseLiveActionHandler.handle(context, c07y1.toString());
                }
                EnterAnimAppLogger.LIZ.getClass();
                MiddlewareLiveLogger.inst().sendLog("livesdk_package_open_effect_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("package_id", str), TuplesKt.to("to_user_id", str3)), C274780Aj3.class, IRoom.class);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS29S0600000_32 aLambdaS29S0600000_32, Object obj) {
        ICommonChatMessage iCommonChatMessage;
        IFollowInfo followInfo;
        Integer numValueOf;
        AbstractC1587520rIx it = (AbstractC1587520rIx) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        T t2 = it.LIZIZ;
        if ((t2 instanceof ICommonChatMessage) && (iCommonChatMessage = (ICommonChatMessage) t2) != null) {
            Ref.IntRef intRef = (Ref.IntRef) aLambdaS29S0600000_32.l1;
            PublicScreenStateHelper publicScreenStateHelper = (PublicScreenStateHelper) aLambdaS29S0600000_32.l5;
            Ref.IntRef intRef2 = (Ref.IntRef) aLambdaS29S0600000_32.l4;
            Ref.IntRef intRef3 = (Ref.IntRef) aLambdaS29S0600000_32.l2;
            Ref.IntRef intRef4 = (Ref.IntRef) aLambdaS29S0600000_32.l3;
            Ref.IntRef intRef5 = (Ref.IntRef) aLambdaS29S0600000_32.l0;
            intRef.element++;
            publicScreenStateHelper.getClass();
            if (PublicScreenStateHelper.LIZIZ(iCommonChatMessage) > 24) {
                intRef2.element++;
            }
            IBaseUser userInfo = iCommonChatMessage.getUserInfo();
            if (userInfo != null && (followInfo = userInfo.getFollowInfo()) != null && (numValueOf = Integer.valueOf((int) followInfo.getFollowStatus())) != null && (numValueOf.intValue() == 2 || numValueOf.intValue() == 1)) {
                intRef3.element++;
            }
            if (iCommonChatMessage.isHotChat()) {
                intRef4.element++;
            }
            intRef5.element += PublicScreenStateHelper.LIZIZ(iCommonChatMessage);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S0600000_32 aLambdaS29S0600000_32, Object obj) {
        String str;
        C263020ACj c263020ACj;
        AbstractC1625090sHY first;
        C903430ZPm c903430ZPmLJJII;
        NextLiveData<Boolean> nextLiveData;
        C0AE5 c0ae5;
        int iIntValue;
        Integer num;
        AbstractC1625090sHY first2;
        C903430ZPm c903430ZPmLJJII2;
        NextLiveData<Boolean> nextLiveData2;
        AbstractC1625090sHY first3;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Integer num2 = null;
        if (zBooleanValue) {
            Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair = ((BottomRightCommonCardHandler) aLambdaS29S0600000_32.l5).LIZ.get((Integer) aLambdaS29S0600000_32.l1);
            if (pair != null && (first3 = pair.getFirst()) != null) {
                first3.LJJIJLIJ((HybridCard) aLambdaS29S0600000_32.l4);
            }
            Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair2 = ((BottomRightCommonCardHandler) aLambdaS29S0600000_32.l5).LIZ.get((Integer) aLambdaS29S0600000_32.l1);
            if (pair2 != null && (first2 = pair2.getFirst()) != null && (c903430ZPmLJJII2 = first2.LJJII()) != null && (nextLiveData2 = c903430ZPmLJJII2.LIZIZ) != null) {
                nextLiveData2.setValue(Boolean.TRUE);
            }
            InterfaceC1623930sFg interfaceC1623930sFg = ((BottomRightCommonCardHandler) aLambdaS29S0600000_32.l5).LIZLLL;
            if (interfaceC1623930sFg != null) {
                C0AE9 c0ae9 = (C0AE9) aLambdaS29S0600000_32.l0;
                if (c0ae9 != null) {
                    c0ae5 = c0ae9.c;
                } else {
                    c0ae5 = null;
                }
                C1616760s47<C1626410sJg> c1616760s47LIZ = interfaceC1623930sFg.LIZ(c0ae5, MsgWindowPosition.BOTTOM_RIGHT);
                if (c1616760s47LIZ != null) {
                    C0AE9 c0ae92 = (C0AE9) aLambdaS29S0600000_32.l0;
                    if (c0ae92 != null && (num = c0ae92.a) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    c1616760s47LIZ.LIZIZ(C1626020sJ3.LIZ(iIntValue, CardDataState.SHOW, (CommonCardInitScene) aLambdaS29S0600000_32.l3));
                }
            }
        } else {
            Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair3 = ((BottomRightCommonCardHandler) aLambdaS29S0600000_32.l5).LIZ.get((Integer) aLambdaS29S0600000_32.l1);
            if (pair3 != null && (first = pair3.getFirst()) != null && (c903430ZPmLJJII = first.LJJII()) != null && (nextLiveData = c903430ZPmLJJII.LIZIZ) != null) {
                nextLiveData.setValue(Boolean.FALSE);
            }
            Function1 function1 = (Function1) aLambdaS29S0600000_32.l2;
            AbstractC1625410sI4 abstractC1625410sI4 = new AbstractC1625410sI4() { // from class: X.0sI8
            };
            C0AE9 c0ae93 = (C0AE9) aLambdaS29S0600000_32.l0;
            if (c0ae93 != null && (c263020ACj = c0ae93.d) != null) {
                str = c263020ACj.j;
            } else {
                str = null;
            }
            String strValueOf = String.valueOf(str);
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            abstractC1625410sI4.LIZIZ = strValueOf;
            function1.invoke(abstractC1625410sI4);
            ((HybridCard) aLambdaS29S0600000_32.l4).release();
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        BottomRightCommonCardHandler bottomRightCommonCardHandler = (BottomRightCommonCardHandler) aLambdaS29S0600000_32.l5;
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(bottomRightCommonCardHandler.LJII);
            cardAlogParamsBuilder.LIZJ("handleJsEvent");
            cardAlogParamsBuilder.LIZ("preLoadResult", "eventType");
            cardAlogParamsBuilder.LIZ(String.valueOf(zBooleanValue), "params");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        C0AE9 c0ae94 = (C0AE9) aLambdaS29S0600000_32.l0;
        CommonCardInitScene commonCardInitScene = (CommonCardInitScene) aLambdaS29S0600000_32.l3;
        if (interfaceC1623900sFdLIZ2 != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_preload_result");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
            c1624220sG9.LIZIZ(Integer.valueOf(zBooleanValue ? 1 : 0), "result");
            if (c0ae94 != null) {
                num2 = c0ae94.a;
            }
            c1624220sG9.LIZIZ(num2, "type");
            c1624220sG9.LIZIZ(commonCardInitScene, "init_scene");
            interfaceC1623900sFdLIZ2.LJ(c1624220sG9.LIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S0600000_32 aLambdaS29S0600000_32, Object obj) {
        Object second;
        if (((Boolean) obj).booleanValue()) {
            InterceptShowPs interceptShowPs = (InterceptShowPs) aLambdaS29S0600000_32.l5;
            int i = interceptShowPs.LJII + 1;
            interceptShowPs.LJII = i;
            if (i > interceptShowPs.LJI) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prevent stack overflow, the max intercept count is ");
                sb.append(((InterceptShowPs) aLambdaS29S0600000_32.l5).LJI);
                String strRelease = StringBuilderCache.release(sb);
                C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("intercept_show_ps_count_limit");
                c07yyLIZIZ.LIZIZ(strRelease);
                c07yyLIZIZ.LIZLLL();
                InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                if (interfaceC1623900sFdLIZ != null) {
                    interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
                }
                InterceptShowPs interceptShowPs2 = (InterceptShowPs) aLambdaS29S0600000_32.l5;
                interceptShowPs2.LJFF(new ALambdaS114S1200000_32((InterfaceC1625680sIV) aLambdaS29S0600000_32.l1, interceptShowPs2, strRelease, 0));
            } else {
                interceptShowPs.LIZLLL((InterfaceC1625850sIm) aLambdaS29S0600000_32.l0);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((InterceptShowPs) aLambdaS29S0600000_32.l5).LJ.name());
            sb2.append(" try to show but condition isn't satisfied");
            String strRelease2 = StringBuilderCache.release(sb2);
            InterfaceC1623900sFd interfaceC1623900sFd = (InterfaceC1623900sFd) aLambdaS29S0600000_32.l2;
            InterfaceC1625680sIV interfaceC1625680sIV = (InterfaceC1625680sIV) aLambdaS29S0600000_32.l1;
            C1625800sIh c1625800sIh = (C1625800sIh) aLambdaS29S0600000_32.l4;
            if (interfaceC1623900sFd != null) {
                CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                cardAlogParamsBuilder.LIZJ(strRelease2);
                Pair pair = TuplesKt.to("showStrategy", interfaceC1625680sIV);
                int i2 = 0;
                Pair[] pairArr = {pair, TuplesKt.to("cardId", c1625800sIh.LIZIZ.b)};
                do {
                    Pair pair2 = pairArr[i2];
                    if (pair2 != null && (second = pair2.getSecond()) != null) {
                        cardAlogParamsBuilder.LIZ(second, (String) pair2.getFirst());
                    }
                    i2++;
                } while (i2 < 2);
                interfaceC1623900sFd.LIZ(cardAlogParamsBuilder.LIZIZ());
            }
            C07YY c07yyLIZIZ2 = C1623960sFj.LIZIZ("intercept_show_ps_condition_unsatisfied");
            c07yyLIZIZ2.LIZLLL();
            InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
            if (interfaceC1623900sFdLIZ2 != null) {
                interfaceC1623900sFdLIZ2.LIZIZ(new C07YS(c07yyLIZIZ2));
            }
            Disposable disposable = ((InterceptShowPs) aLambdaS29S0600000_32.l5).LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            InterfaceC1623880sFb interfaceC1623880sFb = (InterfaceC1623880sFb) aLambdaS29S0600000_32.l3;
            if (interfaceC1623880sFb != null) {
                interfaceC1623880sFb.LLJI(((C1625800sIh) aLambdaS29S0600000_32.l4).LIZIZ);
            }
            InterceptShowPs interceptShowPs3 = (InterceptShowPs) aLambdaS29S0600000_32.l5;
            interceptShowPs3.LJFF(new ALambdaS114S1200000_32((InterfaceC1625680sIV) aLambdaS29S0600000_32.l1, interceptShowPs3, strRelease2, 1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0600000_32(Ref.IntRef intRef, PublicScreenStateHelper publicScreenStateHelper, Ref.IntRef intRef2, Ref.IntRef intRef3, Ref.IntRef intRef4, Ref.IntRef intRef5, int i) {
        super(1);
        this.$t = i;
        this.l1 = intRef;
        this.l5 = publicScreenStateHelper;
        this.l4 = intRef2;
        this.l2 = intRef3;
        this.l3 = intRef4;
        this.l0 = intRef5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0600000_32(C1604150rjm c1604150rjm, ViewGroup viewGroup, OpenAssetVideoPlayer openAssetVideoPlayer, Context context, C1604610rkW c1604610rkW, C1604630rkY c1604630rkY, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1604150rjm;
        this.l4 = viewGroup;
        this.l5 = openAssetVideoPlayer;
        this.l1 = context;
        this.l3 = c1604610rkW;
        this.l2 = c1604630rkY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS29S0600000_32(BottomRightCommonCardHandler bottomRightCommonCardHandler, BottomRightCommonCardHandler bottomRightCommonCardHandler2, Integer num, HybridCard hybridCard, C0AE9 c0ae9, CommonCardInitScene commonCardInitScene, Function1<? super AbstractC1625410sI4, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l5 = bottomRightCommonCardHandler;
        this.l1 = bottomRightCommonCardHandler2;
        this.l4 = num;
        this.l0 = hybridCard;
        this.l3 = c0ae9;
        this.l2 = commonCardInitScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS29S0600000_32(InterceptShowPs interceptShowPs, InterceptShowPs interceptShowPs2, InterfaceC1625850sIm<C1625800sIh> interfaceC1625850sIm, InterfaceC1623900sFd interfaceC1623900sFd, InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFb, C1625800sIh c1625800sIh, InterfaceC1625680sIV interfaceC1625680sIV) {
        super(1);
        this.$t = interfaceC1625680sIV;
        this.l5 = interceptShowPs;
        this.l0 = interceptShowPs2;
        this.l2 = interfaceC1625850sIm;
        this.l3 = interfaceC1623900sFd;
        this.l4 = interfaceC1623880sFb;
        this.l1 = c1625800sIh;
    }
}
