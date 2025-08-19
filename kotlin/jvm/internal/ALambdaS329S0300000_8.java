package kotlin.jvm.internal;

import X.AbstractC699680RPv;
import X.C0F2U;
import X.C0F2W;
import X.C0F43;
import X.C0F5S;
import X.C0FH6;
import X.C0FQE;
import X.C0LKR;
import X.C1567205y7;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C1835810xlQ;
import X.C1836630xmk;
import X.C1848800y6N;
import X.C382520EsR;
import X.C382530EsS;
import X.C699670RPu;
import X.InterfaceC371120Ea3;
import X.InterfaceC385540ExJ;
import X.InterfaceC387050Ezk;
import X.InterfaceC387450F0y;
import X.InterfaceC387740F2b;
import Y.AConsumerS96S0100000_8;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.componentsmarket.impl.components.kmp.KmpElementWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupCreateFragment;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.resize.ImageResizeState;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.types.DiyPropParser;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment;
import com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteMobUtils;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionType;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteManagementMode;
import com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class ALambdaS329S0300000_8 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS329S0300000_8(GroupCreateFragment groupCreateFragment, GroupCreateFragment groupCreateFragment2, CreateGroupParams createGroupParams, List<Long> list) {
        super(2);
        this.$t = list;
        this.l2 = groupCreateFragment;
        this.l1 = groupCreateFragment2;
        this.l0 = createGroupParams;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            default:
                return null;
        }
    }

    /* renamed from: invoke-0kLqBqw$0, reason: not valid java name */
    public final C0F2U m3130invoke0kLqBqw$0(InterfaceC371120Ea3 interfaceC371120Ea3, long j) {
        if (C0F43.LJII(j) != Integer.MAX_VALUE) {
            InterfaceC387050Ezk interfaceC387050Ezk = (InterfaceC387050Ezk) this.l1;
            LayoutDirection layoutDirection = LayoutDirection.Ltr;
            int iLJII = C0F43.LJII(j) - interfaceC371120Ea3.LJJIJIIJIL(PaddingKt.LIZIZ(interfaceC387050Ezk, layoutDirection) + PaddingKt.LIZ((InterfaceC387050Ezk) this.l1, layoutDirection));
            InterfaceC387740F2b interfaceC387740F2b = (InterfaceC387740F2b) this.l0;
            InterfaceC387450F0y interfaceC387450F0y = (InterfaceC387450F0y) this.l2;
            int[] intArray = CollectionsKt___CollectionsKt.toIntArray(interfaceC387740F2b.LIZ(iLJII, interfaceC371120Ea3.LJJIJIIJIL(interfaceC387450F0y.LIZ())));
            int[] iArr = new int[intArray.length];
            interfaceC387450F0y.LIZJ(interfaceC371120Ea3, iLJII, intArray, layoutDirection, iArr);
            return new C0F2U(intArray, iArr);
        }
        "LazyVerticalGrid's width should be bound by parent.".toString();
        throw new IllegalArgumentException("LazyVerticalGrid's width should be bound by parent.");
    }

    /* renamed from: invoke-0kLqBqw$1, reason: not valid java name */
    public final C0F2W m3131invoke0kLqBqw$1(InterfaceC371120Ea3 interfaceC371120Ea3, long j) {
        if (C0F43.LJII(j) != Integer.MAX_VALUE) {
            InterfaceC387050Ezk interfaceC387050Ezk = (InterfaceC387050Ezk) this.l1;
            LayoutDirection layoutDirection = LayoutDirection.Ltr;
            int iLJII = C0F43.LJII(j) - interfaceC371120Ea3.LJJIJIIJIL(PaddingKt.LIZIZ(interfaceC387050Ezk, layoutDirection) + PaddingKt.LIZ((InterfaceC387050Ezk) this.l1, layoutDirection));
            InterfaceC385540ExJ interfaceC385540ExJ = (InterfaceC385540ExJ) this.l0;
            InterfaceC387450F0y interfaceC387450F0y = (InterfaceC387450F0y) this.l2;
            int[] iArrLIZ = interfaceC385540ExJ.LIZ(iLJII, interfaceC371120Ea3.LJJIJIIJIL(interfaceC387450F0y.LIZ()));
            int[] iArr = new int[iArrLIZ.length];
            interfaceC387450F0y.LIZJ(interfaceC371120Ea3, iLJII, iArrLIZ, layoutDirection, iArr);
            return new C0F2W(iArr, iArrLIZ);
        }
        "LazyVerticalStaggeredGrid's width should be bound by parent.".toString();
        throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
    }

    public static /* synthetic */ Object invoke$0(ALambdaS329S0300000_8 aLambdaS329S0300000_8, Object obj, Object obj2) {
        return aLambdaS329S0300000_8.m3130invoke0kLqBqw$0((InterfaceC371120Ea3) obj, ((C0F43) obj2).LIZ);
    }

    public static /* synthetic */ Object invoke$1(ALambdaS329S0300000_8 aLambdaS329S0300000_8, Object obj, Object obj2) {
        return aLambdaS329S0300000_8.m3131invoke0kLqBqw$1((InterfaceC371120Ea3) obj, ((C0F43) obj2).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS329S0300000_8 aLambdaS329S0300000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            CompositionLocalsKt.LIZ((AndroidComposeView) aLambdaS329S0300000_8.l1, (C0FH6) aLambdaS329S0300000_8.l2, (Function2) aLambdaS329S0300000_8.l0, c0f5s, 72);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS329S0300000_8 aLambdaS329S0300000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            KmpElementWrapper kmpElementWrapper = (KmpElementWrapper) aLambdaS329S0300000_8.l2;
            kmpElementWrapper.b.LIZ(kmpElementWrapper.a.invoke((ComposeView) aLambdaS329S0300000_8.l1, (C1567205y7) aLambdaS329S0300000_8.l0), c0f5s);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS329S0300000_8 aLambdaS329S0300000_8, Object obj, Object obj2) throws NumberFormatException {
        String anchorUid = (String) obj;
        Intrinsics.checkNotNullParameter(anchorUid, "anchorUid");
        long j = Long.parseLong(anchorUid);
        String secUid = C0FQE.LIZIZ().getSecUid();
        C1836630xmk.LIZ.fetchLiveRoomAdminList(j, secUid, (String) obj2).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new ALambdaS231S0300000_8((List) aLambdaS329S0300000_8.l0, (List<? extends IMMember>) aLambdaS329S0300000_8.l2, (GroupMemberListViewModel) aLambdaS329S0300000_8.l1, (ArrayList<IMMember>) 31), 20), new AConsumerS96S0100000_8(new ALambdaS231S0300000_8((List) aLambdaS329S0300000_8.l0, (List<? extends IMMember>) aLambdaS329S0300000_8.l2, (GroupMemberListViewModel) aLambdaS329S0300000_8.l1, (ArrayList<IMMember>) 32), 20));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS329S0300000_8 aLambdaS329S0300000_8, Object obj, Object obj2) {
        String unzipPath;
        ImageResizeState state = (ImageResizeState) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C382520EsR.LIZ[state.ordinal()];
        if (i != 2) {
            if (i == 3) {
                AppCompatActivity appCompatActivity = ((RecordStickerLogicComponent) aLambdaS329S0300000_8.l2).b;
                CreativeStyleToastFactory.LIZJ(appCompatActivity, appCompatActivity.getString(R.string.__res_0x7f1100ca));
            }
        } else {
            if (bitmap != null) {
                AbstractC699680RPv abstractC699680RPv = (AbstractC699680RPv) aLambdaS329S0300000_8.l1;
                Effect effect = (Effect) aLambdaS329S0300000_8.l0;
                if (effect != null) {
                    unzipPath = effect.getUnzipPath();
                } else {
                    unzipPath = null;
                }
                DiyPropParser.LJIIL(abstractC699680RPv, unzipPath, new Bitmap[]{bitmap}, null, null);
            }
            ((RecordStickerLogicComponent) aLambdaS329S0300000_8.l2).b1 = 1;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS329S0300000_8 aLambdaS329S0300000_8, Object obj, Object obj2) {
        Integer value;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        RecentDeleteViewModel recentDeleteViewModel = ((RecentDeleteFragment) aLambdaS329S0300000_8.l2).f;
        if (recentDeleteViewModel != null) {
            List<String> list = (List) aLambdaS329S0300000_8.l1;
            int value2 = RecentDeleteActionType.DELETE.getValue();
            RecentDeleteFragment recentDeleteFragment = (RecentDeleteFragment) aLambdaS329S0300000_8.l2;
            recentDeleteViewModel.bl1(list, value2, recentDeleteFragment.B, recentDeleteFragment.A);
        }
        Lazy lazy = RecentDeleteMobUtils.LIZ;
        List list2 = (List) aLambdaS329S0300000_8.l0;
        RecentDeleteViewModel recentDeleteViewModel2 = ((RecentDeleteFragment) aLambdaS329S0300000_8.l2).f;
        Boolean value3 = null;
        if (recentDeleteViewModel2 != null && (mutableLiveData2 = recentDeleteViewModel2.g) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        RecentDeleteViewModel recentDeleteViewModel3 = ((RecentDeleteFragment) aLambdaS329S0300000_8.l2).f;
        if (recentDeleteViewModel3 != null && (mutableLiveData = recentDeleteViewModel3.i) != null) {
            value3 = mutableLiveData.getValue();
        }
        RecentDeleteMobUtils.LJ(list2, value, value3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS329S0300000_8 aLambdaS329S0300000_8, Object obj, Object obj2) {
        String unzipPath;
        ImageResizeState state = (ImageResizeState) obj;
        List bitmapList = (List) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(bitmapList, "bitmapList");
        int i = C382530EsS.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    ((RecordStickerLogicComponent) aLambdaS329S0300000_8.l2).T0().RK(true);
                } else {
                    ((RecordStickerLogicComponent) aLambdaS329S0300000_8.l2).T0().RK(true);
                    AppCompatActivity appCompatActivity = ((RecordStickerLogicComponent) aLambdaS329S0300000_8.l2).b;
                    CreativeStyleToastFactory.LIZJ(appCompatActivity, appCompatActivity.getString(R.string.__res_0x7f1100ca));
                }
            } else {
                if (!bitmapList.isEmpty()) {
                    C699670RPu c699670RPu = C699670RPu.LIZIZ;
                    Effect effect = (Effect) aLambdaS329S0300000_8.l1;
                    if (effect != null) {
                        unzipPath = effect.getUnzipPath();
                    } else {
                        unzipPath = null;
                    }
                    DiyPropParser.LJIIL(c699670RPu, unzipPath, (Bitmap[]) bitmapList.toArray(new Bitmap[0]), null, new ALambdaS839S0100000_8((RecordStickerLogicComponent) aLambdaS329S0300000_8.l2, 401));
                } else {
                    ((RecordStickerLogicComponent) aLambdaS329S0300000_8.l2).T0().RK(true);
                }
                ((RecordStickerLogicComponent) aLambdaS329S0300000_8.l2).b1 = ((List) aLambdaS329S0300000_8.l0).size();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS329S0300000_8 aLambdaS329S0300000_8, Object obj, Object obj2) {
        Integer value;
        Boolean value2;
        ArrayList arrayList;
        int i;
        long j;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        RecentDeleteViewModel recentDeleteViewModel = ((RecentDeleteFragment) aLambdaS329S0300000_8.l2).f;
        if (recentDeleteViewModel != null) {
            List<String> list = (List) aLambdaS329S0300000_8.l1;
            int value3 = RecentDeleteActionType.RESTORE.getValue();
            RecentDeleteFragment recentDeleteFragment = (RecentDeleteFragment) aLambdaS329S0300000_8.l2;
            recentDeleteViewModel.bl1(list, value3, recentDeleteFragment.B, recentDeleteFragment.A);
        }
        Lazy lazy = RecentDeleteMobUtils.LIZ;
        List list2 = (List) aLambdaS329S0300000_8.l0;
        RecentDeleteViewModel recentDeleteViewModel2 = ((RecentDeleteFragment) aLambdaS329S0300000_8.l2).f;
        ArrayList arrayList2 = null;
        if (recentDeleteViewModel2 != null && (mutableLiveData2 = recentDeleteViewModel2.g) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        RecentDeleteViewModel recentDeleteViewModel3 = ((RecentDeleteFragment) aLambdaS329S0300000_8.l2).f;
        if (recentDeleteViewModel3 != null && (mutableLiveData = recentDeleteViewModel3.i) != null) {
            value2 = mutableLiveData.getValue();
        } else {
            value2 = null;
        }
        IAVMobService iAVMobServiceLIZ = RecentDeleteMobUtils.LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (list2 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Aweme) it.next()).getAid());
                }
            } else {
                arrayList = null;
            }
            eventMapBuilderNewBuilder.appendParam("item_id", arrayList);
            if (list2 != null) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    AwemeStatus status = ((Aweme) it2.next()).getStatus();
                    if (status != null) {
                        j = status.softExpireTime;
                    } else {
                        j = 0;
                    }
                    arrayList2.add(Integer.valueOf((int) ((j + 86399) / 86400)));
                }
            }
            eventMapBuilderNewBuilder.appendParam("remain_day", arrayList2);
            int mode = RecentDeleteManagementMode.MANAGE.getMode();
            if (value != null && value.intValue() == mode) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_multiple_choice", i);
            eventMapBuilderNewBuilder.appendParam("is_select_all", Intrinsics.areEqual(value2, Boolean.TRUE) ? 1 : 0);
            iAVMobServiceLIZ.onEventV3("recycle_bin_reset_confirm", eventMapBuilderNewBuilder.builder());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS329S0300000_8 aLambdaS329S0300000_8, Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer statusCode;
        Conversation conversation = (Conversation) obj;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj2;
        ((GroupCreateFragment) aLambdaS329S0300000_8.l2).hideRequestLoading();
        String strValueOf = ProfileManager.VERSION;
        String str6 = null;
        if (conversation != null) {
            GroupCreateFragment groupCreateFragment = (GroupCreateFragment) aLambdaS329S0300000_8.l2;
            List list = (List) aLambdaS329S0300000_8.l0;
            CreateGroupParams createGroupParams = (CreateGroupParams) aLambdaS329S0300000_8.l1;
            if (c1835810xlQ != null) {
                str2 = c1835810xlQ.LJ;
            } else {
                str2 = null;
            }
            CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, str2);
            if (checkMsgInfo == null || ((statusCode = checkMsgInfo.getStatusCode()) != null && statusCode.intValue() == 0)) {
                checkMsgInfo = null;
            }
            String str7 = C1848800y6N.LIZ;
            String conversationId = conversation.getConversationId();
            EnterRelationParams enterRelationParams = groupCreateFragment.k;
            if (enterRelationParams != null) {
                str3 = enterRelationParams.F;
            } else {
                str3 = null;
            }
            String str8 = groupCreateFragment.f10696t;
            if (!list.isEmpty()) {
                strValueOf = String.valueOf(list.size() + 1);
            }
            C1848800y6N.LJJIJ(conversationId, "success", str8, str3, null, null, null, strValueOf, null, ConversationExtKt.LJJJJ(conversation), ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation), ConversationExtKt.LJJJI(conversation), createGroupParams.getExtParams(), 50928);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTitlebarRightClick callback: success start->");
            sb.append(conversation.getConversationId());
            CrashlyticsWrapper.log(4, "GroupCreateFragment", StringBuilderCache.release(sb));
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            Context context = groupCreateFragment.getContext();
            if (context == null) {
                context = C1740710vI2.LIZJ();
            }
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
            c0lkr.LIZLLL = conversation.getConversationId();
            EnterRelationParams enterRelationParams2 = groupCreateFragment.k;
            if (enterRelationParams2 != null) {
                str4 = enterRelationParams2.F;
            } else {
                str4 = null;
            }
            c0lkr.LJI = str4;
            if (TextUtils.isEmpty(groupCreateFragment.f10696t)) {
                str5 = "create_group";
            } else {
                str5 = groupCreateFragment.f10696t;
            }
            c0lkr.LJII = str5;
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setEnterFromEnum(9);
            businessExtra.setGroupCheckMsg(checkMsgInfo);
            c0lkr.LJIIIIZZ = businessExtra;
            c0lkr.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_chat_create_group_type", "100")));
            iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
            if (TextUtils.equals(groupCreateFragment.f10696t, "cell") || TextUtils.equals(groupCreateFragment.f10696t, "cell_onsite")) {
                C1754270vdu.LJI().forceRefresh();
            }
            FragmentActivity activity = groupCreateFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else {
            CreateGroupParams createGroupParams2 = (CreateGroupParams) aLambdaS329S0300000_8.l1;
            GroupCreateFragment groupCreateFragment2 = (GroupCreateFragment) aLambdaS329S0300000_8.l2;
            List list2 = (List) aLambdaS329S0300000_8.l0;
            if (c1835810xlQ != null) {
                str = c1835810xlQ.LJ;
            } else {
                str = null;
            }
            CheckMsgInfo checkMsgInfo2 = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, str);
            int iIntValue = -1;
            if (checkMsgInfo2 != null) {
                Context context2 = groupCreateFragment2.getContext();
                String statusMsg = checkMsgInfo2.getStatusMsg();
                if (statusMsg == null) {
                    statusMsg = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140cc);
                    Intrinsics.checkNotNullExpressionValue(statusMsg, "getString(...)");
                }
                C1745020vOz.LJ(context2, statusMsg);
                if (c1835810xlQ != null) {
                    Integer statusCode2 = checkMsgInfo2.getStatusCode();
                    if (statusCode2 != null) {
                        iIntValue = statusCode2.intValue();
                    }
                    c1835810xlQ.LJFF = iIntValue;
                }
            } else {
                C1745020vOz.LJ(groupCreateFragment2.getContext(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140cc));
                if (c1835810xlQ != null) {
                    c1835810xlQ.LJFF = -1;
                }
            }
            String str9 = C1848800y6N.LIZ;
            EnterRelationParams enterRelationParams3 = groupCreateFragment2.k;
            if (enterRelationParams3 != null) {
                str6 = enterRelationParams3.F;
            }
            String str10 = groupCreateFragment2.f10696t;
            if (!list2.isEmpty()) {
                strValueOf = String.valueOf(list2.size() + 1);
            }
            C1848800y6N.LJJIJ(null, "failure", str10, str6, null, null, null, strValueOf, null, null, null, null, createGroupParams2.getExtParams(), 65264);
            groupCreateFragment2.w = false;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS329S0300000_8(AndroidComposeView androidComposeView, AndroidComposeView androidComposeView2, C0FH6 c0fh6, Function2<? super C0F5S, ? super Integer, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = androidComposeView;
        this.l2 = androidComposeView2;
        this.l0 = c0fh6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS329S0300000_8(Effect effect, Effect effect2, RecordStickerLogicComponent recordStickerLogicComponent, List<MediaData> list) {
        super(2);
        this.$t = list;
        this.l1 = effect;
        this.l2 = effect2;
        this.l0 = recordStickerLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS329S0300000_8(KmpElementWrapper kmpElementWrapper, KmpElementWrapper<T> kmpElementWrapper2, ComposeView composeView, C1567205y7 c1567205y7) {
        super(2);
        this.$t = c1567205y7;
        this.l2 = kmpElementWrapper;
        this.l1 = kmpElementWrapper2;
        this.l0 = composeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS329S0300000_8(AbstractC699680RPv abstractC699680RPv, Effect effect, RecordStickerLogicComponent recordStickerLogicComponent, int i) {
        super(2);
        this.$t = i;
        this.l1 = abstractC699680RPv;
        this.l0 = effect;
        this.l2 = recordStickerLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS329S0300000_8(InterfaceC387050Ezk interfaceC387050Ezk, InterfaceC385540ExJ interfaceC385540ExJ, InterfaceC387450F0y interfaceC387450F0y, int i) {
        super(2);
        this.$t = i;
        this.l1 = interfaceC387050Ezk;
        this.l0 = interfaceC385540ExJ;
        this.l2 = interfaceC387450F0y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS329S0300000_8(InterfaceC387050Ezk interfaceC387050Ezk, InterfaceC387740F2b interfaceC387740F2b, InterfaceC387450F0y interfaceC387450F0y, int i) {
        super(2);
        this.$t = i;
        this.l1 = interfaceC387050Ezk;
        this.l0 = interfaceC387740F2b;
        this.l2 = interfaceC387450F0y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS329S0300000_8(List list, List<? extends IMMember> list2, GroupMemberListViewModel groupMemberListViewModel, ArrayList<IMMember> arrayList) {
        super(2);
        this.$t = arrayList;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = groupMemberListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS329S0300000_8(RecentDeleteFragment recentDeleteFragment, RecentDeleteFragment recentDeleteFragment2, List<String> list, List<? extends Aweme> list2) {
        super(2);
        this.$t = list2;
        this.l2 = recentDeleteFragment;
        this.l1 = recentDeleteFragment2;
        this.l0 = list;
    }
}
