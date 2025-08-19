package kotlin.jvm.internal;

import X.C11A7;
import X.C1382170lxk;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C1847660y4X;
import X.C19464310yk;
import X.C2239881Cet;
import X.C2242191Cic;
import X.C2242211Cie;
import X.C2242221Cif;
import X.C2245551Co2;
import X.C2245971Coi;
import X.C2249551CuU;
import X.C2250881Cwd;
import X.C2250971Cwm;
import X.InterfaceC20541715Jk;
import X.ViewOnClickListenerC2242151CiY;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.cutsame.resourcefetcher.EffectResourceFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel;
import com.ss.android.ugc.aweme.emoji.bean.WordCheckResponse;
import com.ss.android.ugc.aweme.emoji.xemoji.model.AiEmoji;
import com.ss.android.ugc.aweme.following.refactor.blocks.MultiIconLabelCellBlock;
import com.ss.android.ugc.aweme.im.abtest.IMPlatformInnerPushPromoteChatSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLightFriendActivePushAniTimeSetting;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ScenarioSayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendOnlineColdLaunchNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.holidaywishes.HolidayWishPushWidget;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushUIInfo;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserInfoFollowLabel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import com.ss.android.ugc.flow.api.OpenListener;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public class ALambdaS73S1300000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS73S1300000_48(C2242211Cie c2242211Cie, C2242211Cie c2242211Cie2, String str, Ref.ObjectRef<String> objectRef, ViewOnClickListenerC2242151CiY viewOnClickListenerC2242151CiY) {
        super(1);
        this.$t = viewOnClickListenerC2242151CiY;
        this.l2 = c2242211Cie;
        this.s0 = c2242211Cie2;
        this.l1 = str;
        this.l3 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS73S1300000_48(ConcurrentHashMap concurrentHashMap, ConcurrentHashMap<String, C11A7> concurrentHashMap2, String str, List<String> list, InterfaceC20541715Jk interfaceC20541715Jk) {
        super(1);
        this.$t = interfaceC20541715Jk;
        this.l2 = concurrentHashMap;
        this.s0 = concurrentHashMap2;
        this.l3 = str;
        this.l1 = list;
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
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        C2239881Cet.LIZ((List) aLambdaS73S1300000_48.l3, (Function1) aLambdaS73S1300000_48.l1, aLambdaS73S1300000_48.s0, (List) aLambdaS73S1300000_48.l2, (Effect) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        WordCheckResponse wordCheckResponse = (WordCheckResponse) obj;
        boolean zLJJLIIIJLJLI = wordCheckResponse.LJJLIIIJLJLI();
        if (wordCheckResponse.LJJLIIIJLJLI()) {
            zLJJLIIIJLJLI = ((AIEmojiViewModel) aLambdaS73S1300000_48.l3).jl1((AiEmoji) aLambdaS73S1300000_48.l1, aLambdaS73S1300000_48.s0);
        }
        ((Function1) aLambdaS73S1300000_48.l2).invoke(Boolean.valueOf(zLJJLIIIJLJLI));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        C2242191Cic showTextLabel = (C2242191Cic) obj;
        Intrinsics.checkNotNullParameter(showTextLabel, "$this$showTextLabel");
        String strLIZJ = ((C2242211Cie) aLambdaS73S1300000_48.l2).LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "铁粉";
        }
        showTextLabel.LJII = strLIZJ;
        showTextLabel.LJI = new ALambdaS105S1300000_48((C2242211Cie) aLambdaS73S1300000_48.l2, (C2242211Cie) aLambdaS73S1300000_48.s0, (String) aLambdaS73S1300000_48.l1, (Ref.ObjectRef<String>) aLambdaS73S1300000_48.l3, (ViewOnClickListenerC2242151CiY) 7);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        C2242221Cif showImageIconLabel = (C2242221Cif) obj;
        Intrinsics.checkNotNullParameter(showImageIconLabel, "$this$showImageIconLabel");
        showImageIconLabel.LJII = ((C2242211Cie) aLambdaS73S1300000_48.l2).LIZIZ();
        showImageIconLabel.LJIIIZ = Integer.valueOf(R.drawable.__res_0x7f085c32);
        showImageIconLabel.LJI = new ALambdaS105S1300000_48((C2242211Cie) aLambdaS73S1300000_48.l2, (C2242211Cie) aLambdaS73S1300000_48.s0, (String) aLambdaS73S1300000_48.l1, (Ref.ObjectRef<String>) aLambdaS73S1300000_48.l3, (ViewOnClickListenerC2242151CiY) 8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        int i;
        C2242221Cif showImageIconLabel = (C2242221Cif) obj;
        Intrinsics.checkNotNullParameter(showImageIconLabel, "$this$showImageIconLabel");
        if (((C2242211Cie) aLambdaS73S1300000_48.l2).LJ() == 18) {
            i = R.drawable.__res_0x7f085c35;
        } else {
            i = R.drawable.__res_0x7f085c31;
        }
        showImageIconLabel.LJIIIIZZ = Integer.valueOf(i);
        showImageIconLabel.LJI = new ALambdaS105S1300000_48((C2242211Cie) aLambdaS73S1300000_48.l2, (C2242211Cie) aLambdaS73S1300000_48.s0, (String) aLambdaS73S1300000_48.l1, (Ref.ObjectRef<String>) aLambdaS73S1300000_48.l3, (ViewOnClickListenerC2242151CiY) 9);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        int i;
        C2242221Cif showImageIconLabel = (C2242221Cif) obj;
        Intrinsics.checkNotNullParameter(showImageIconLabel, "$this$showImageIconLabel");
        showImageIconLabel.LJII = ((UserInfoFollowLabel) aLambdaS73S1300000_48.l1).getLabelIcon();
        C19464310yk c19464310yk = (C19464310yk) ((MultiIconLabelCellBlock) aLambdaS73S1300000_48.l3).LIZIZ;
        if (c19464310yk != null) {
            i = c19464310yk.LIZIZ;
        } else {
            i = R.drawable.__res_0x7f082010;
        }
        showImageIconLabel.LJIIIZ = Integer.valueOf(i);
        showImageIconLabel.LJI = new ALambdaS105S1300000_48((UserInfoFollowLabel) aLambdaS73S1300000_48.l1, (User) aLambdaS73S1300000_48.l2, aLambdaS73S1300000_48.s0, (MultiIconLabelCellBlock) aLambdaS73S1300000_48.l3, 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            FriendActivePushHandler friendActivePushHandler = (FriendActivePushHandler) aLambdaS73S1300000_48.l3;
            FriendActiveContent friendActiveContent = (FriendActiveContent) aLambdaS73S1300000_48.l1;
            String strBusinessType = aLambdaS73S1300000_48.s0;
            InnerPushMessage innerPushMessage = (InnerPushMessage) aLambdaS73S1300000_48.l2;
            friendActivePushHandler.setUserActiveStatus(friendActiveContent);
            if (strBusinessType == null) {
                strBusinessType = friendActivePushHandler.businessType();
            }
            InnerPushRequest innerPushRequestObtainInnerPushRequest = friendActivePushHandler.obtainInnerPushRequest(strBusinessType, friendActiveContent, innerPushMessage, iMUser);
            String[] strArr = IMPlatformInnerPushPromoteChatSetting.LIZ;
            if (IMPlatformInnerPushPromoteChatSetting.LIZ(friendActivePushHandler.businessType())) {
                friendActivePushHandler.addInnerPushRequest(innerPushRequestObtainInnerPushRequest);
            } else {
                InnerPushService.createIInnerPushServicebyMonsterPlugin(false).addInnerPushRequest(innerPushRequestObtainInnerPushRequest, friendActivePushHandler);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aLambdaS73S1300000_48.l2;
        String str = aLambdaS73S1300000_48.s0;
        concurrentHashMap.put(str, new C11A7(str, zBooleanValue, false));
        IMSecuritySchemeHelper.LIZ.LIZ((ConcurrentHashMap) aLambdaS73S1300000_48.l2, (List) aLambdaS73S1300000_48.l3, (InterfaceC20541715Jk) aLambdaS73S1300000_48.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aLambdaS73S1300000_48.l2;
        String str = aLambdaS73S1300000_48.s0;
        concurrentHashMap.put(str, new C11A7(str, zBooleanValue, false));
        IMSecuritySchemeHelper.LIZ.LIZ((ConcurrentHashMap) aLambdaS73S1300000_48.l2, (List) aLambdaS73S1300000_48.l3, (InterfaceC20541715Jk) aLambdaS73S1300000_48.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aLambdaS73S1300000_48.l2;
        String str = aLambdaS73S1300000_48.s0;
        concurrentHashMap.put(str, new C11A7(str, zBooleanValue, false));
        IMSecuritySchemeHelper.LIZ.LIZ((ConcurrentHashMap) aLambdaS73S1300000_48.l2, (List) aLambdaS73S1300000_48.l3, (InterfaceC20541715Jk) aLambdaS73S1300000_48.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        IFlowPluginService iFlowPluginService = (IFlowPluginService) obj;
        C2249551CuU c2249551CuU = (C2249551CuU) aLambdaS73S1300000_48.l3;
        if (!c2249551CuU.LIZIZ) {
            TransmitHandler transmitHandler = c2249551CuU.LIZJ;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
            PopupToast popupToast = c2249551CuU.LIZLLL;
            if (popupToast != null) {
                popupToast.dismiss();
            }
        }
        if (iFlowPluginService == null) {
            ALog.i("FlowRouteAction", "open async: Flow plugin is uninstalled");
            C2249551CuU c2249551CuU2 = (C2249551CuU) aLambdaS73S1300000_48.l3;
            if (!c2249551CuU2.LIZIZ) {
                DuxToast.showText(c2249551CuU2.LIZ, "加载失败，请稍后重试");
            }
        } else {
            ALog.i("FlowRouteAction", "open async: Flow plugin is installed");
            iFlowPluginService.setCommonTrackInfo((Bundle) aLambdaS73S1300000_48.l2);
            Context context = (Context) aLambdaS73S1300000_48.l1;
            String str = aLambdaS73S1300000_48.s0;
            Bundle bundle = (Bundle) aLambdaS73S1300000_48.l2;
            final C2249551CuU c2249551CuU3 = (C2249551CuU) aLambdaS73S1300000_48.l3;
            iFlowPluginService.openPage(context, str, bundle, new OpenListener() { // from class: X.1CuT
                @Override // com.ss.android.ugc.flow.api.OpenListener
                public final void onLaunchInfoFailure(long j, String str2) {
                }

                @Override // com.ss.android.ugc.flow.api.OpenListener
                public final void onLaunchInfoSuccess() {
                    ALog.i("FlowRouteAction", "onLaunchInfoSuccess");
                }

                @Override // com.ss.android.ugc.flow.api.OpenListener
                public final void onLaunchInfoRequested() {
                    ALog.i("FlowRouteAction", "onLaunchInfoRequested");
                    c2249551CuU3.LIZ();
                }

                @Override // com.ss.android.ugc.flow.api.OpenListener
                public final void onCompleted(int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCompleted, code=");
                    sb.append(i);
                    ALog.i("FlowRouteAction", StringBuilderCache.release(sb));
                    C2249551CuU c2249551CuU4 = c2249551CuU3;
                    if (!c2249551CuU4.LIZIZ) {
                        TransmitHandler transmitHandler2 = c2249551CuU4.LIZJ;
                        if (transmitHandler2 != null) {
                            QmiHandler.removeCallbacksAndMessages2(transmitHandler2, null);
                        }
                        PopupToast popupToast2 = c2249551CuU4.LIZLLL;
                        if (popupToast2 != null) {
                            popupToast2.dismiss();
                        }
                    }
                    if (i != 0) {
                        C2249551CuU c2249551CuU5 = c2249551CuU3;
                        if (!c2249551CuU5.LIZIZ) {
                            DuxToast.showText(c2249551CuU5.LIZ, "加载失败，请稍后重试");
                        }
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        int i;
        C2242221Cif showImageIconLabel = (C2242221Cif) obj;
        Intrinsics.checkNotNullParameter(showImageIconLabel, "$this$showImageIconLabel");
        if (((UserInfoFollowLabel) aLambdaS73S1300000_48.l1).getLabelType() == 18) {
            C19464310yk c19464310yk = (C19464310yk) ((MultiIconLabelCellBlock) aLambdaS73S1300000_48.l3).LIZIZ;
            if (c19464310yk != null) {
                i = c19464310yk.LIZJ;
            } else {
                i = R.drawable.__res_0x7f082012;
            }
        } else {
            C19464310yk c19464310yk2 = (C19464310yk) ((MultiIconLabelCellBlock) aLambdaS73S1300000_48.l3).LIZIZ;
            if (c19464310yk2 != null) {
                i = c19464310yk2.LIZLLL;
            } else {
                i = R.drawable.__res_0x7f08200e;
            }
        }
        showImageIconLabel.LJIIIIZZ = Integer.valueOf(i);
        showImageIconLabel.LJI = new ALambdaS105S1300000_48((UserInfoFollowLabel) aLambdaS73S1300000_48.l1, (User) aLambdaS73S1300000_48.l2, aLambdaS73S1300000_48.s0, (MultiIconLabelCellBlock) aLambdaS73S1300000_48.l3, 3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS73S1300000_48 r10, java.lang.Object r11) {
        /*
            com.ss.android.ugc.aweme.base.api.BaseResponse r11 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r11
            int r0 = r11.error_code
            if (r0 != 0) goto Lbe
            java.lang.Object r3 = r10.l3
            X.1Cwd r3 = (X.C2250881Cwd) r3
            java.lang.String r2 = r10.s0
            java.lang.Object r0 = r10.l2
            android.view.View r0 = (android.view.View) r0
            r1 = 0
            r3.j2(r0, r2, r1)
            java.lang.Object r7 = r10.l3
            X.1Cwd r7 = (X.C2250881Cwd) r7
            java.lang.Object r8 = r10.l1
            X.1Cwm r8 = (X.C2250971Cwm) r8
            java.lang.Object r6 = r10.l2
            android.view.View r6 = (android.view.View) r6
            r7.getClass()
            android.content.Context r5 = r6.getContext()
            if (r8 == 0) goto L33
            X.1Cwy r0 = r8.LIZ
            if (r0 == 0) goto L33
            java.lang.String r4 = r0.LJIILIIL()
            if (r4 != 0) goto L35
        L33:
            java.lang.String r4 = ""
        L35:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.e
            X.15oe r9 = com.bytedance.android.livehostapi.business.depend.share.ShareParams.buildUponRoom(r0)
            java.lang.String r0 = "buildUponRoom(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.e
            r3 = 0
            if (r0 == 0) goto Lce
            java.lang.String r0 = r0.getAnchorShareText()
        L49:
            r9.LJIIZILJ = r0
            r9.LJJIJIL = r1
            com.bytedance.android.livehostapi.business.depend.share.ShareScene r0 = com.bytedance.android.livehostapi.business.depend.share.ShareScene.LIVE
            r9.LJJIJL = r0
            com.ss.android.ugc.aweme.invite.model.InvitePanelConfig r0 = r7.a
            if (r0 == 0) goto Lcc
            java.util.HashMap r1 = r0.LIZIZ()
            if (r1 == 0) goto Lcc
            java.lang.String r0 = "function_type"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Lcc
            int r1 = r2.hashCode()
            r0 = 106541(0x1a02d, float:1.49296E-40)
            if (r1 == r0) goto Lc1
            r0 = 108270587(0x67413fb, float:4.590598E-35)
            if (r1 != r0) goto Lcc
            java.lang.String r0 = "radio"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lcc
            r2 = 2102(0x836, float:2.946E-42)
        L7d:
            android.os.Bundle r1 = r9.LIZIZ()
            java.lang.String r0 = "aweType"
            r1.putInt(r0, r2)
            com.bytedance.android.livehostapi.business.depend.share.ShareParams r1 = r9.LIZ()
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto Lb3
            if (r8 == 0) goto L94
            X.1Cwy r3 = r8.LIZ
        L94:
            com.ss.android.ugc.aweme.im.service.model.IMUser r3 = X.C2251101Cwz.LIZLLL(r3)
            com.ss.android.ugc.aweme.share.service.IShareUtilService r0 = com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl.LJJJLIIL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage r2 = r0.parseLive(r1, r5)
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalShareService r1 = r0.getShareService()
            X.1Cws r0 = new X.1Cws
            r0.<init>()
            r1.LJJIJ(r5, r3, r2, r0)
        Lb3:
            java.lang.Object r0 = r10.l3
            X.1Cwd r0 = (X.C2250881Cwd) r0
            kotlin.jvm.functions.Function0<? extends java.lang.Object> r0 = r0.f
            if (r0 == 0) goto Lbe
            r0.invoke()
        Lbe:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc1:
            java.lang.String r0 = "ktv"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lcc
            r2 = 2101(0x835, float:2.944E-42)
            goto L7d
        Lcc:
            r2 = -1
            goto L7d
        Lce:
            r0 = r3
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS73S1300000_48.invoke$10(kotlin.jvm.internal.ALambdaS73S1300000_48, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        InnerPushTemplateInfo templateInfo;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && iMUser.getFollowStatus() == 2) {
            C2245551Co2 c2245551Co2 = (C2245551Co2) aLambdaS73S1300000_48.l3;
            String str = aLambdaS73S1300000_48.s0;
            if (str == null) {
                c2245551Co2.getClass();
                str = "holiday_greeting";
            }
            ScenarioSayHelloContent scenarioSayHelloContent = (ScenarioSayHelloContent) aLambdaS73S1300000_48.l1;
            InnerPushMessage innerPushMessage = (InnerPushMessage) aLambdaS73S1300000_48.l2;
            c2245551Co2.getClass();
            if (innerPushMessage != null && (templateInfo = innerPushMessage.getTemplateInfo()) != null) {
                templateInfo.setWidgetInfo(new InnerPushUIInfo(1, 1, 2, 1, 0, 0, 0, 0, 1, 0, 1));
            }
            InnerPushRequest innerPushRequest = new InnerPushRequest(str, InnerPushPriority.Priority20, new BannerWindowConfig(new HolidayWishPushWidget(c2245551Co2), scenarioSayHelloContent, str), KickInnerPushPolicy.None, innerPushMessage, new ALambdaS573S0200000_48(c2245551Co2, scenarioSayHelloContent, 42));
            innerPushRequest.setMaxRetryCount(100);
            innerPushRequest.setMaxOverTime(300000);
            innerPushRequest.setAdaptOldPush(true);
            String strAddInnerPushRequest = ((C2245551Co2) aLambdaS73S1300000_48.l3).addInnerPushRequest(innerPushRequest);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showInnerPush requestId ");
            sb.append(strAddInnerPushRequest);
            IMLog.LIZ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS73S1300000_48 aLambdaS73S1300000_48, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && iMUser.getUid() != null) {
            FriendOnlineColdLaunchNotificationWidgetNB friendOnlineColdLaunchNotificationWidgetNB = (FriendOnlineColdLaunchNotificationWidgetNB) aLambdaS73S1300000_48.l3;
            View view = (View) aLambdaS73S1300000_48.l2;
            View view2 = (View) aLambdaS73S1300000_48.l1;
            friendOnlineColdLaunchNotificationWidgetNB.getClass();
            String strLIZ = C2245971Coi.LIZ();
            if (friendOnlineColdLaunchNotificationWidgetNB.getLeftShowTime() > ImLightFriendActivePushAniTimeSetting.LIZ()) {
                LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                C1735060v8v c1735060v8v = new C1735060v8v();
                c1735060v8v.LJFF(friendOnlineColdLaunchNotificationWidgetNB.c);
                c1735060v8v.LJIILIIL(iMUser.getUid());
                c1735060v8v.LJI(new C1734970v8m("click_inner_push", strLIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "online_friend")), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "online_friend")), null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048560));
                c1735060v8v.LIZIZ(new C1737590vD0(view2, view));
                c1735060v8v.LJII(new C1382170lxk(true, 2));
                lightInteractionService.LIZJ(c1735060v8v.LIZ());
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "FriendOnlineColdLaunchNotificationWidgetNB_sendLightText_delayHandler");
                TransmitHandler transmitHandler2 = transmitHandler;
                friendOnlineColdLaunchNotificationWidgetNB.b = transmitHandler2;
                if (transmitHandler2 != null) {
                    transmitHandler2.postDelayed(friendOnlineColdLaunchNotificationWidgetNB.f, ImLightFriendActivePushAniTimeSetting.LIZ());
                }
                Context context = friendOnlineColdLaunchNotificationWidgetNB.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                friendOnlineColdLaunchNotificationWidgetNB.getRootBannerView();
                C1847660y4X.LIZ(iMUser, context, strLIZ, AFLambdaS346S0000000_48.get$arr$(319));
            } else {
                BaseBannerView.dismiss$default(friendOnlineColdLaunchNotificationWidgetNB, false, false, new ALambdaS172S1200000_48(friendOnlineColdLaunchNotificationWidgetNB, iMUser, strLIZ, 6), 3, null);
                Context context2 = friendOnlineColdLaunchNotificationWidgetNB.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                friendOnlineColdLaunchNotificationWidgetNB.getRootBannerView();
                C1847660y4X.LIZ(iMUser, context2, strLIZ, new ALambdaS879S0100000_48(friendOnlineColdLaunchNotificationWidgetNB, 298));
            }
        } else {
            FriendOnlineColdLaunchNotificationWidgetNB friendOnlineColdLaunchNotificationWidgetNB2 = (FriendOnlineColdLaunchNotificationWidgetNB) aLambdaS73S1300000_48.l3;
            String str = aLambdaS73S1300000_48.s0;
            friendOnlineColdLaunchNotificationWidgetNB2.getClass();
            BaseBannerView.dismiss$default(friendOnlineColdLaunchNotificationWidgetNB2, false, false, new ALambdaS82S2100000_48(friendOnlineColdLaunchNotificationWidgetNB2, str, C2245971Coi.LIZ(), 5), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S1300000_48(C2250881Cwd c2250881Cwd, String str, View view, C2250971Cwm c2250971Cwm, int i) {
        super(1);
        this.$t = i;
        this.l3 = c2250881Cwd;
        this.s0 = str;
        this.l2 = view;
        this.l1 = c2250971Cwm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S1300000_48(FriendActivePushHandler friendActivePushHandler, FriendActiveContent friendActiveContent, String str, InnerPushMessage innerPushMessage, int i) {
        super(1);
        this.$t = i;
        this.l3 = friendActivePushHandler;
        this.l1 = friendActiveContent;
        this.s0 = str;
        this.l2 = innerPushMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S1300000_48(C2245551Co2 c2245551Co2, String str, ScenarioSayHelloContent scenarioSayHelloContent, InnerPushMessage innerPushMessage, int i) {
        super(1);
        this.$t = i;
        this.l3 = c2245551Co2;
        this.s0 = str;
        this.l1 = scenarioSayHelloContent;
        this.l2 = innerPushMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S1300000_48(C2249551CuU c2249551CuU, Bundle bundle, Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = c2249551CuU;
        this.l2 = bundle;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS73S1300000_48(List list, List<String> list2, Function1<? super String, Unit> function1, String str, List<EffectResourceFetcher.EffectItem> list3) {
        super(1);
        this.$t = list3;
        this.l3 = list;
        this.l1 = list2;
        this.s0 = function1;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S1300000_48(FriendOnlineColdLaunchNotificationWidgetNB friendOnlineColdLaunchNotificationWidgetNB, View view, View view2, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = friendOnlineColdLaunchNotificationWidgetNB;
        this.l2 = view;
        this.l1 = view2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS73S1300000_48(AIEmojiViewModel aIEmojiViewModel, AIEmojiViewModel aIEmojiViewModel2, AiEmoji aiEmoji, String str, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = aIEmojiViewModel;
        this.l1 = aIEmojiViewModel2;
        this.s0 = aiEmoji;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S1300000_48(UserInfoFollowLabel userInfoFollowLabel, MultiIconLabelCellBlock multiIconLabelCellBlock, User user, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = userInfoFollowLabel;
        this.l3 = multiIconLabelCellBlock;
        this.l2 = user;
        this.s0 = str;
    }
}
