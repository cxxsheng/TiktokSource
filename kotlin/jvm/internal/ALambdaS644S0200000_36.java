package kotlin.jvm.internal;

import X.AbstractC1842920xwt;
import X.C08NT;
import X.C0LKR;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1744080vNT;
import X.C1750770vYG;
import X.C1752360vap;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1843010xx2;
import X.C1848800y6N;
import X.C1855070yGU;
import X.C1900440zRf;
import X.InterfaceC1836980xnJ;
import X.InterfaceC1844340xzB;
import X.InterfaceC393790FPi;
import Y.AConsumerS123S0100000_36;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.incentive_chat.api.model.InviteType;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.IncentiveChatSearchShareListAdapter;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.adapter.IncentiveGroupSelectListAdapter;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.picker.ChainAction;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.group.adapter.GroupSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.group.CreateGroupShareDialog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ALambdaS644S0200000_36 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS644S0200000_36(IncentiveChatSearchShareListAdapter incentiveChatSearchShareListAdapter, LifecycleOwner lifecycleOwner, int i) {
        super(3);
        this.$t = i;
        this.l1 = incentiveChatSearchShareListAdapter;
        this.l0 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS644S0200000_36(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, CreateGroupShareDialog createGroupShareDialog) {
        super(3);
        this.$t = createGroupShareDialog;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS644S0200000_36(GroupSelectListAdapter groupSelectListAdapter, LifecycleOwner lifecycleOwner, int i) {
        super(3);
        this.$t = i;
        this.l1 = groupSelectListAdapter;
        this.l0 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS644S0200000_36(SearchShareListAdapter searchShareListAdapter, IMContact iMContact, int i) {
        super(3);
        this.$t = i;
        this.l1 = searchShareListAdapter;
        this.l0 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS644S0200000_36(C1843010xx2 c1843010xx2, LifecycleOwner lifecycleOwner, int i) {
        super(3);
        this.$t = i;
        this.l1 = c1843010xx2;
        this.l0 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS644S0200000_36(Function0 function0, Function0<Unit> function02, BottomSheetDialog bottomSheetDialog) {
        super(3);
        this.$t = bottomSheetDialog;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS644S0200000_36(IncentiveGroupSelectListAdapter incentiveGroupSelectListAdapter, LifecycleOwner lifecycleOwner, int i) {
        super(3);
        this.$t = i;
        this.l1 = incentiveGroupSelectListAdapter;
        this.l0 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS644S0200000_36(SearchShareListAdapter searchShareListAdapter, LifecycleOwner lifecycleOwner, int i) {
        super(3);
        this.$t = i;
        this.l1 = searchShareListAdapter;
        this.l0 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS644S0200000_36(CreateGroupAndShareSelectFragment createGroupAndShareSelectFragment, CreateGroupAndShareSelectFragment createGroupAndShareSelectFragment2, List<IMContact> list) {
        super(3);
        this.$t = list;
        this.l1 = createGroupAndShareSelectFragment;
        this.l0 = createGroupAndShareSelectFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS644S0200000_36(AvCallViewDelegate avCallViewDelegate, View view, int i) {
        super(3);
        this.$t = i;
        this.l1 = avCallViewDelegate;
        this.l0 = view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS644S0200000_36 aLambdaS644S0200000_36, Object obj, Object obj2, Object obj3) {
        VoipInfoV2 voipInfoV2;
        List list = (List) obj;
        ((Boolean) obj2).booleanValue();
        if (list != null && (voipInfoV2 = (VoipInfoV2) CollectionsKt___CollectionsKt.firstOrNull(list)) != null && voipInfoV2.isStatusValid()) {
            XrRoomInfo xrRoomInfo = ((AvCallViewDelegate) aLambdaS644S0200000_36.l1).e;
            if (xrRoomInfo != null) {
                xrRoomInfo.LJJJJI(voipInfoV2.getBiz_info());
            }
            ((AvCallViewDelegate) aLambdaS644S0200000_36.l1).LJJLIIIJILLIZJL((View) aLambdaS644S0200000_36.l0, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS644S0200000_36 aLambdaS644S0200000_36, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        ChainAction chainAction = (ChainAction) obj2;
        if (((Boolean) obj3).booleanValue()) {
            ((Function0) aLambdaS644S0200000_36.l1).invoke();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("actionChain中断了！index:");
            sb.append(iIntValue);
            sb.append(", action: ");
            sb.append(chainAction);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS644S0200000_36 aLambdaS644S0200000_36, Object obj, Object obj2, Object obj3) {
        boolean z;
        SharePackage sharePackage = (SharePackage) obj;
        BaseContent baseContent = (BaseContent) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if (sharePackage != null) {
            CreateGroupAndShareSelectFragment createGroupAndShareSelectFragment = (CreateGroupAndShareSelectFragment) aLambdaS644S0200000_36.l1;
            List list = (List) aLambdaS644S0200000_36.l0;
            if (iIntValue == 0) {
                z = true;
            } else {
                z = false;
            }
            IImShareCallback iImShareCallback = createGroupAndShareSelectFragment.N;
            if (!z) {
                iImShareCallback = null;
            }
            CreateGroupAndShareSelectFragment.rW(sharePackage, baseContent, list, iImShareCallback);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS644S0200000_36 aLambdaS644S0200000_36, Object obj, Object obj2, Object obj3) {
        boolean z;
        SharePackage sharePackage = (SharePackage) obj;
        BaseContent baseContent = (BaseContent) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if (sharePackage != null) {
            SearchShareListAdapter searchShareListAdapter = (SearchShareListAdapter) aLambdaS644S0200000_36.l1;
            IMContact iMContact = (IMContact) aLambdaS644S0200000_36.l0;
            if (iIntValue == 0) {
                z = true;
            } else {
                z = false;
            }
            IImShareCallback iImShareCallback = searchShareListAdapter.E;
            if (!z) {
                iImShareCallback = null;
            }
            searchShareListAdapter.LLLZLL(iMContact, sharePackage, baseContent, iImShareCallback, searchShareListAdapter.I);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS644S0200000_36 aLambdaS644S0200000_36, Object obj, Object obj2, Object obj3) {
        AbstractC1842920xwt abstractC1842920xwt;
        FragmentActivity fragmentActivity;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (iIntValue != 4) {
            if (iIntValue != 6) {
                if (iIntValue == 10 && ((IncentiveChatSearchShareListAdapter) aLambdaS644S0200000_36.l1).getItem(iIntValue2) != null) {
                    ((IncentiveChatSearchShareListAdapter) aLambdaS644S0200000_36.l1).notifyItemChanged(iIntValue2);
                }
            } else {
                IMContact item = ((IncentiveChatSearchShareListAdapter) aLambdaS644S0200000_36.l1).getItem(iIntValue2);
                if (item != null) {
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS644S0200000_36.l0;
                    IncentiveChatSearchShareListAdapter incentiveChatSearchShareListAdapter = (IncentiveChatSearchShareListAdapter) aLambdaS644S0200000_36.l1;
                    if (lifecycleOwner instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) lifecycleOwner;
                    } else {
                        fragmentActivity = null;
                    }
                    C1752360vap c1752360vap = C1752360vap.LIZ;
                    if (fragmentActivity == null) {
                        Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
                        if (activityLIZIZ instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) activityLIZIZ;
                        } else {
                            fragmentActivity = null;
                        }
                    }
                    C1752360vap.LIZ(c1752360vap, null, item, null, fragmentActivity, incentiveChatSearchShareListAdapter.E, null, null, null, null, null, 992);
                }
            }
        } else {
            IMContact item2 = ((IncentiveChatSearchShareListAdapter) aLambdaS644S0200000_36.l1).getItem(iIntValue2);
            if (item2 != null) {
                IncentiveChatSearchShareListAdapter incentiveChatSearchShareListAdapter2 = (IncentiveChatSearchShareListAdapter) aLambdaS644S0200000_36.l1;
                if (incentiveChatSearchShareListAdapter2.LLLZIL(item2) && (abstractC1842920xwt = (AbstractC1842920xwt) incentiveChatSearchShareListAdapter2.P.getValue()) != null) {
                    abstractC1842920xwt.ol1(item2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS644S0200000_36 aLambdaS644S0200000_36, Object obj, Object obj2, Object obj3) {
        String str;
        IMContact item;
        FragmentActivity fragmentActivity;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (iIntValue != 4) {
            if (iIntValue == 6 && (item = ((C1843010xx2) aLambdaS644S0200000_36.l1).getItem(iIntValue2)) != null) {
                LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS644S0200000_36.l0;
                C1843010xx2 c1843010xx2 = (C1843010xx2) aLambdaS644S0200000_36.l1;
                if (lifecycleOwner instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) lifecycleOwner;
                } else {
                    fragmentActivity = null;
                }
                C1752360vap c1752360vap = C1752360vap.LIZ;
                if (fragmentActivity == null) {
                    Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
                    if (activityLIZIZ instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) activityLIZIZ;
                    } else {
                        fragmentActivity = null;
                    }
                }
                C1752360vap.LIZ(c1752360vap, null, item, null, fragmentActivity, c1843010xx2.E, null, null, null, null, null, 992);
            }
        } else {
            IMContact item2 = ((C1843010xx2) aLambdaS644S0200000_36.l1).getItem(iIntValue2);
            if (item2 != null) {
                C1843010xx2 c1843010xx22 = (C1843010xx2) aLambdaS644S0200000_36.l1;
                if (item2 instanceof IMUser) {
                    AbstractC1842920xwt abstractC1842920xwt = (AbstractC1842920xwt) c1843010xx22.P.getValue();
                    if (abstractC1842920xwt != null) {
                        abstractC1842920xwt.ol1(item2);
                    }
                    InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
                    SearchShareListViewModel searchShareListViewModel = (SearchShareListViewModel) c1843010xx22.P.getValue();
                    String str2 = "";
                    if (searchShareListViewModel == null || (str = searchShareListViewModel.F) == null) {
                        str = "";
                    }
                    String uid = ((IMUser) item2).getUid();
                    if (uid != null) {
                        str2 = uid;
                    }
                    interfaceC1836980xnJJoin.LJIIIZ(str, CollectionsKt__CollectionsJVMKt.listOf(str2), true, 5, null, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS644S0200000_36 aLambdaS644S0200000_36, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        ChainAction chainAction = (ChainAction) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        if (StringExtKt.isNotNullOrEmpty((String) ((Ref.ObjectRef) aLambdaS644S0200000_36.l0).element)) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = ((CreateGroupShareDialog) aLambdaS644S0200000_36.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, C1900440zRf.LJFF(R.string.__res_0x7f113dd9), null, null, 0, false, null, false, 252, null);
            CreateGroupShareDialog createGroupShareDialog = (CreateGroupShareDialog) aLambdaS644S0200000_36.l1;
            T t2 = ((Ref.ObjectRef) aLambdaS644S0200000_36.l0).element;
            Intrinsics.checkNotNull(t2);
            createGroupShareDialog.showCreateGroupShareQrCodeDialog((String) t2);
            ((CreateGroupShareDialog) aLambdaS644S0200000_36.l1).dismiss();
        }
        if (!zBooleanValue) {
            IMModuleTag iMModuleTag = IMModuleTag.CREATE_GROUP_SHARE_QR_CODE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ActionChain中断: [index=");
            sb.append(iIntValue);
            sb.append(", action=");
            sb.append(chainAction);
            sb.append(']');
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS644S0200000_36 aLambdaS644S0200000_36, Object obj, Object obj2, Object obj3) {
        IMConversation iMConversation;
        Observable observableObserveOn;
        Observable observableSubscribeOn;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        IMContact iMContactLLLZIL = ((IncentiveGroupSelectListAdapter) aLambdaS644S0200000_36.l1).getItem(iIntValue2);
        if ((iMContactLLLZIL instanceof IMConversation) && (iMConversation = (IMConversation) iMContactLLLZIL) != null) {
            Object obj4 = (LifecycleOwner) aLambdaS644S0200000_36.l0;
            IncentiveGroupSelectListAdapter incentiveGroupSelectListAdapter = (IncentiveGroupSelectListAdapter) aLambdaS644S0200000_36.l1;
            if (iIntValue != 4) {
                if (iIntValue != 6) {
                    if (iIntValue == 9) {
                        C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                        if (c1838840xqJ.LIZJ().LJIIL(iMConversation.getConversationId())) {
                            InterfaceC393790FPi interfaceC393790FPiQuit = c1838840xqJ.quit();
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type android.content.Context");
                            interfaceC393790FPiQuit.LJFF((Context) obj4, false, iMConversation.getConversationId(), new ALambdaS561S0200000_36(incentiveGroupSelectListAdapter, iMConversation, 90));
                        } else {
                            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type android.content.Context");
                            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                            c0lkr.LIZLLL = iMConversation.getConversationId();
                            c0lkr.LJI = "contact_list";
                            c0lkr.LJII = "comprehensive_entry";
                            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                            businessExtra.setEnterFromEnum(7);
                            businessExtra.setNeedHalfScreen(true);
                            c0lkr.LJIIIIZZ = businessExtra;
                            iChatRoomServiceLIZIZ.LJJLIIIJJI((Context) obj4, c0lkr.LIZ(), null);
                        }
                    }
                } else {
                    C1838840xqJ c1838840xqJ2 = C1838840xqJ.LIZIZ;
                    if (c1838840xqJ2.LIZJ().LJIIL(iMConversation.getConversationId())) {
                        InterfaceC393790FPi interfaceC393790FPiQuit2 = c1838840xqJ2.quit();
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type android.content.Context");
                        interfaceC393790FPiQuit2.LJFF((Context) obj4, false, iMConversation.getConversationId(), new ALambdaS561S0200000_36(incentiveGroupSelectListAdapter, iMConversation, 91));
                    } else {
                        IChatRoomService iChatRoomServiceLIZIZ2 = C1754270vdu.LIZIZ();
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type android.content.Context");
                        C0LKR c0lkr2 = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                        c0lkr2.LIZLLL = iMConversation.getConversationId();
                        c0lkr2.LJI = "contact_list";
                        c0lkr2.LJII = "comprehensive_entry";
                        EnterChatParamsV2.BusinessExtra businessExtra2 = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                        businessExtra2.setEnterFromEnum(7);
                        businessExtra2.setNeedHalfScreen(true);
                        c0lkr2.LJIIIIZZ = businessExtra2;
                        iChatRoomServiceLIZIZ2.LJJLIIIJJI((Context) obj4, c0lkr2.LIZ(), null);
                    }
                }
            } else {
                C1838840xqJ c1838840xqJ3 = C1838840xqJ.LIZIZ;
                if (c1838840xqJ3.LIZJ().LJIIL(iMConversation.getConversationId())) {
                    InterfaceC393790FPi interfaceC393790FPiQuit3 = c1838840xqJ3.quit();
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type android.content.Context");
                    interfaceC393790FPiQuit3.LJFF((Context) obj4, false, iMConversation.getConversationId(), new ALambdaS561S0200000_36(incentiveGroupSelectListAdapter, iMConversation, 89));
                } else {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (!NetworkUtils.isNetworkAvailable(platformAbility.getApplication().getApplicationContext())) {
                        DuxToast.showToast(platformAbility.getApplication().getApplicationContext(), "当前无网络，请稍后重试", (Drawable) null);
                    } else {
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
                        if (conversationLJII != null) {
                            Long lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
                            String conversationId = conversationLJII.getConversationId();
                            if (lValueOf != null) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                InterfaceC1844340xzB interfaceC1844340xzBLJFF = C1855070yGU.LIZIZ.LJFF();
                                if (interfaceC1844340xzBLJFF != null) {
                                    Observable observableLJJ = interfaceC1844340xzBLJFF.LJJ(InviteType.ON_SITE_INVITED.getValue(), lValueOf.toString(), conversationId, "");
                                    if (observableLJJ != null && (observableObserveOn = observableLJJ.observeOn(AndroidSchedulers.mainThread())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null) {
                                        observableSubscribeOn.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS44S0200100_36(incentiveGroupSelectListAdapter, lValueOf, jCurrentTimeMillis, 3), 25), new AConsumerS123S0100000_36((Function1) new ALambdaS44S0200100_36(incentiveGroupSelectListAdapter, lValueOf, jCurrentTimeMillis, 4), 25));
                                    }
                                }
                            }
                        }
                        incentiveGroupSelectListAdapter.notifyDataSetChanged();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS644S0200000_36 r82, java.lang.Object r83, java.lang.Object r84, java.lang.Object r85) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS644S0200000_36.invoke$4(kotlin.jvm.internal.ALambdaS644S0200000_36, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v14, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /* JADX WARN: Type inference failed for: r4v20, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS644S0200000_36 aLambdaS644S0200000_36, Object obj, Object obj2, Object obj3) {
        SharePackage sharePackageSl1;
        SharePackage sharePackageSl12;
        SharePackage sharePackageSl13;
        SharePackage sharePackageSl14;
        C08NT c08nt;
        SharePackage sharePackageSl15;
        Bundle extras;
        Object obj4;
        SharePackage sharePackageSl16;
        Bundle extras2;
        IMContact item;
        SharePackage sharePackageSl17;
        SharePackage sharePackageSl18;
        FragmentActivity fragmentActivity;
        SharePackage sharePackageSl19;
        Object obj5;
        SharePackage sharePackageSl110;
        Bundle extras3;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (iIntValue != 0) {
            if (iIntValue != 2) {
                String string = null;
                FragmentActivity fragmentActivity2 = null;
                string = null;
                string = null;
                if (iIntValue != 4) {
                    if (iIntValue == 6 && (item = ((SearchShareListAdapter) aLambdaS644S0200000_36.l1).getItem(iIntValue2)) != null) {
                        SearchShareListAdapter searchShareListAdapter = (SearchShareListAdapter) aLambdaS644S0200000_36.l1;
                        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS644S0200000_36.l0;
                        SearchShareListViewModel searchShareListViewModelLLLZZ = searchShareListAdapter.LLLZZ();
                        if (searchShareListViewModelLLLZZ != null) {
                            sharePackageSl17 = searchShareListViewModelLLLZZ.sl1();
                        } else {
                            sharePackageSl17 = null;
                        }
                        C1744080vNT.LJI(view, sharePackageSl17, LinkScene.OUT_SHARE);
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        IShareAbility share = platformAbility.getShare();
                        SearchShareListViewModel searchShareListViewModelLLLZZ2 = searchShareListAdapter.LLLZZ();
                        if (searchShareListViewModelLLLZZ2 != null) {
                            sharePackageSl18 = searchShareListViewModelLLLZZ2.sl1();
                        } else {
                            sharePackageSl18 = null;
                        }
                        Aweme awemeExtractAwemeFromSharePackage = share.extractAwemeFromSharePackage(sharePackageSl18);
                        if (awemeExtractAwemeFromSharePackage == null) {
                            SearchShareListViewModel searchShareListViewModelLLLZZ3 = searchShareListAdapter.LLLZZ();
                            if (searchShareListViewModelLLLZZ3 != null && (sharePackageSl110 = searchShareListViewModelLLLZZ3.sl1()) != null && (extras3 = sharePackageSl110.getExtras()) != null) {
                                obj5 = extras3.get("item_id_string");
                            } else {
                                obj5 = null;
                            }
                            awemeExtractAwemeFromSharePackage = platformAbility.getAweme().getAwemeById((String) obj5);
                        }
                        if (lifecycleOwner instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) lifecycleOwner;
                        } else {
                            fragmentActivity = null;
                        }
                        C1752360vap c1752360vap = C1752360vap.LIZ;
                        SearchShareListViewModel searchShareListViewModelLLLZZ4 = searchShareListAdapter.LLLZZ();
                        if (searchShareListViewModelLLLZZ4 != null) {
                            sharePackageSl19 = searchShareListViewModelLLLZZ4.sl1();
                        } else {
                            sharePackageSl19 = null;
                        }
                        if (fragmentActivity == null) {
                            Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
                            if (activityLIZIZ instanceof FragmentActivity) {
                                fragmentActivity2 = (FragmentActivity) activityLIZIZ;
                            }
                        } else {
                            fragmentActivity2 = fragmentActivity;
                        }
                        C1752360vap.LIZ(c1752360vap, awemeExtractAwemeFromSharePackage, item, sharePackageSl19, fragmentActivity2, searchShareListAdapter.E, null, null, searchShareListAdapter.I, null, null, 864);
                        C08NT c08nt2 = searchShareListAdapter.D;
                        if (c08nt2 != null) {
                            c08nt2.LIZ(false);
                        }
                    }
                } else {
                    IMContact item2 = ((SearchShareListAdapter) aLambdaS644S0200000_36.l1).getItem(iIntValue2);
                    if (item2 != null) {
                        SearchShareListAdapter searchShareListAdapter2 = (SearchShareListAdapter) aLambdaS644S0200000_36.l1;
                        SearchShareListViewModel searchShareListViewModelLLLZZ5 = searchShareListAdapter2.LLLZZ();
                        if (searchShareListViewModelLLLZZ5 != null) {
                            sharePackageSl1 = searchShareListViewModelLLLZZ5.sl1();
                        } else {
                            sharePackageSl1 = null;
                        }
                        C1744080vNT.LJI(view, sharePackageSl1, LinkScene.OUT_SHARE);
                        if (searchShareListAdapter2.LLLZIL(item2)) {
                            SearchShareListViewModel searchShareListViewModelLLLZZ6 = searchShareListAdapter2.LLLZZ();
                            if (searchShareListViewModelLLLZZ6 != null) {
                                sharePackageSl12 = searchShareListViewModelLLLZZ6.sl1();
                            } else {
                                sharePackageSl12 = null;
                            }
                            if (!C1750770vYG.LIZJ(sharePackageSl12, item2)) {
                                UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1149eb);
                            } else {
                                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                                IShareAbility share2 = platformAbility2.getShare();
                                SearchShareListViewModel searchShareListViewModelLLLZZ7 = searchShareListAdapter2.LLLZZ();
                                if (searchShareListViewModelLLLZZ7 != null) {
                                    sharePackageSl13 = searchShareListViewModelLLLZZ7.sl1();
                                } else {
                                    sharePackageSl13 = null;
                                }
                                ?? ExtractAwemeFromSharePackage = share2.extractAwemeFromSharePackage(sharePackageSl13);
                                objectRef.element = ExtractAwemeFromSharePackage;
                                if (ExtractAwemeFromSharePackage == 0) {
                                    SearchShareListViewModel searchShareListViewModelLLLZZ8 = searchShareListAdapter2.LLLZZ();
                                    if (searchShareListViewModelLLLZZ8 != null && (sharePackageSl16 = searchShareListViewModelLLLZZ8.sl1()) != null && (extras2 = sharePackageSl16.getExtras()) != null) {
                                        obj4 = extras2.get("item_id_string");
                                    } else {
                                        obj4 = null;
                                    }
                                    objectRef.element = platformAbility2.getAweme().getAwemeById((String) obj4);
                                }
                                platformAbility2.getPrivacy().LJIIIZ((Aweme) objectRef.element, CollectionsKt__CollectionsKt.mutableListOf(item2), new ALambdaS155S0400000_36(searchShareListAdapter2, (SearchShareListAdapter) item2, (IMContact) view, (View) objectRef, (Ref.ObjectRef<Aweme>) 14));
                                SearchShareListViewModel searchShareListViewModelLLLZZ9 = searchShareListAdapter2.LLLZZ();
                                if (searchShareListViewModelLLLZZ9 != null && (sharePackageSl15 = searchShareListViewModelLLLZZ9.sl1()) != null && (extras = sharePackageSl15.getExtras()) != null) {
                                    string = extras.getString("aweType");
                                }
                                if (Intrinsics.areEqual(string, "2610") && (c08nt = searchShareListAdapter2.D) != null) {
                                    c08nt.LIZ(true);
                                }
                                SearchShareListViewModel searchShareListViewModelLLLZZ10 = searchShareListAdapter2.LLLZZ();
                                if (searchShareListViewModelLLLZZ10 != null && (sharePackageSl14 = searchShareListViewModelLLLZZ10.sl1()) != null && Intrinsics.areEqual(sharePackageSl14.getItemType(), "emoji_resource")) {
                                    String str = C1848800y6N.LIZ;
                                    C1848800y6N.LJLJJI(1, sharePackageSl14);
                                }
                            }
                        }
                    }
                    Function2<? super Integer, ? super Integer, Boolean> function2 = ((SearchShareListAdapter) aLambdaS644S0200000_36.l1).F;
                    if (function2 != null) {
                        function2.invoke(2147483644, Integer.valueOf(iIntValue2));
                    }
                }
            } else {
                SearchShareListViewModel searchShareListViewModelLLLZZ11 = ((SearchShareListAdapter) aLambdaS644S0200000_36.l1).LLLZZ();
                if (searchShareListViewModelLLLZZ11 != null && searchShareListViewModelLLLZZ11.B) {
                    if (((SearchShareListAdapter) aLambdaS644S0200000_36.l1).LLLZL(iIntValue2)) {
                        C1744080vNT.LJI(view, ((SearchShareListAdapter) aLambdaS644S0200000_36.l1).LLLZZ(), LinkScene.OUT_SHARE);
                    } else {
                        C1744080vNT.LJ(view, LinkScene.OUT_SHARE);
                    }
                }
            }
        } else if (((SearchShareListAdapter) aLambdaS644S0200000_36.l1).LLLZL(iIntValue2)) {
            C1744080vNT.LJI(view, ((SearchShareListAdapter) aLambdaS644S0200000_36.l1).LLLZZ(), LinkScene.OUT_SHARE);
        } else {
            C1744080vNT.LJ(view, LinkScene.OUT_SHARE);
        }
        return Unit.INSTANCE;
    }
}
