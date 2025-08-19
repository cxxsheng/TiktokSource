package kotlin.jvm.internal;

import X.AbstractC1816510xGI;
import X.AbstractC1835890xlY;
import X.AbstractC1840860xtZ;
import X.C0FPF;
import X.C0FPZ;
import X.C0FQ7;
import X.C0FRR;
import X.C0FXX;
import X.C0FYW;
import X.C1822290xPc;
import X.C1822560xQ3;
import X.C1832440xfz;
import X.C1835210xkS;
import X.C1838280xpP;
import X.C1838840xqJ;
import X.C1838960xqV;
import X.C1839930xs4;
import X.C1840930xtg;
import X.C1852440yCF;
import X.C1865690yXc;
import X.C393810FPk;
import X.C394660FSr;
import X.C394670FSs;
import X.C395730FWu;
import X.C395880FXj;
import X.C399460Fef;
import X.C399490Fei;
import X.InterfaceC1823350xRK;
import X.InterfaceC1838950xqU;
import X.InterfaceC1838970xqW;
import X.InterfaceC1857390yKE;
import X.InterfaceC1864910yWM;
import android.content.Context;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager;
import com.bytedance.android.xr.floating.IXrFloatWindow;
import com.bytedance.android.xr.floating.XrCallingFloatWindowController;
import com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.interaction.model.OperationResponse;
import com.bytedance.android.xr.interaction.utils.FrequencyController;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xrsdk.api.model.ws.OpWsPSM;
import com.bytedance.android.xrsdk.api.sdk.IXrRingToneService;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupAutoRemoveExpiredBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupChatAlbumListBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupChatMemberListBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupChatShareAwemeListBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupDissolveAndExitBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupDissolveBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupExitBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupInformationBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupLimitBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupSetManagerBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.PublicGroupInfoBlock;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.JumpRingToneParams;
import com.ss.android.ugc.aweme.im.service.model.XrMobRingToneEnterFrom;
import com.ss.android.ugc.aweme.im.service.model.XrMobRingToneEnterMethod;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ui.SettingBottomPushSwitchDialog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AFLambdaS449S0000000_36 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(48);
    public final int $t;

    public static AFLambdaS449S0000000_36 get$arr$(int i) {
        AFLambdaS449S0000000_36 aFLambdaS449S0000000_36 = (AFLambdaS449S0000000_36) arr$.get(i);
        if (aFLambdaS449S0000000_36 != null) {
            return aFLambdaS449S0000000_36;
        }
        arr$.compareAndSet(i, null, new AFLambdaS449S0000000_36(i));
        return (AFLambdaS449S0000000_36) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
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
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS449S0000000_36(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        return C1839930xs4.LIZLLL((IMContact) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        Fragment fragment = (Fragment) obj;
        XrFeedShareSceneManager.c = fragment;
        IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
        if (iXrFeedShareEventCallback != null) {
            XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
            if (xrFeedShareLocalInfo != null) {
                xrFeedShareLocalInfo.LJI = true;
            }
            iXrFeedShareEventCallback.onFeedShareFragmentInit(fragment);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C1835210xkS(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new GroupDissolveAndExitBlock(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new GroupChatAlbumListBlock(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new GroupChatShareAwemeListBlock(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C0FYW(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C0FRR(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new GroupExitBlock(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        final C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new GroupInformationBlock(uiData) { // from class: X.0xjb
            @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupInformationBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupInformationBlock
            public final String LJJIL() {
                return C0FEA.LIZ(R.string.__res_0x7f114178);
            }

            @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupInformationBlock
            public final String LJJIZ() {
                return LJJIL();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uiData);
                Intrinsics.checkNotNullParameter(uiData, "data");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new PublicGroupInfoBlock(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C0FXX(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new GroupAutoRemoveExpiredBlock(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C1832440xfz(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C395730FWu(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C0FPZ(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C394670FSs(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C394660FSr(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new GroupLimitBlock(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new GroupSetManagerBlock(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C393810FPk(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C399490Fei(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C0FPF(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C395880FXj(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new C399460Fef(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        List contacts = (List) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        EventBusWrapper.post(new Object() { // from class: X.0xxS
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        int priority;
        AbstractC1835890xlY abstractC1835890xlY = (AbstractC1835890xlY) obj;
        AbstractC1835890xlY abstractC1835890xlY2 = (AbstractC1835890xlY) obj2;
        if (abstractC1835890xlY == null) {
            priority = 1;
        } else if (abstractC1835890xlY2 == null) {
            priority = -1;
        } else {
            priority = abstractC1835890xlY.getPriority() - abstractC1835890xlY2.getPriority();
        }
        return Integer.valueOf(priority);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        final List oldList = (List) obj;
        final List newList = (List) obj2;
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        return new DiffUtil.Callback(newList, oldList) { // from class: X.0yMl
            public final List<AbstractC1859050yMu> a;
            public final List<AbstractC1859050yMu> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.a.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.b.size();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(newList, "newData");
                Intrinsics.checkNotNullParameter(oldList, "oldData");
                this.a = newList;
                this.b = oldList;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                if (this.b.get(i) == this.a.get(i2)) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                return Intrinsics.areEqual(this.a.get(i2).LJIIZILJ(), this.b.get(i).LJIIZILJ());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        int i;
        long j = ((SessionInteract) obj).c;
        long j2 = ((SessionInteract) obj2).c;
        if (j > j2) {
            i = -1;
        } else if (j == j2) {
            i = 0;
        } else {
            i = 1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        int i;
        long j = ((SessionInteract) obj).c;
        long j2 = ((SessionInteract) obj2).c;
        if (j > j2) {
            i = -1;
        } else if (j == j2) {
            i = 0;
        } else {
            i = 1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        final List oldList = (List) obj;
        final List newList = (List) obj2;
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        return new DiffUtil.Callback() { // from class: X.0yLC
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return newList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return oldList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                if (oldList.get(i) == newList.get(i2)) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                return Intrinsics.areEqual(newList.get(i2).getId(), oldList.get(i).getId());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        Context ctx = (Context) obj2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        AhaUtil.Companion.getClass();
        return Integer.valueOf(C1865690yXc.LJFF(iIntValue, ctx));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        final List oldList = (List) obj;
        final List newList = (List) obj2;
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        return new DiffUtil.Callback() { // from class: X.0yPZ
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return newList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return oldList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                Object obj3 = oldList.get(i);
                Object obj4 = newList.get(i2);
                if ((obj3 instanceof InterfaceC1857730yKm) && (obj4 instanceof InterfaceC1857730yKm)) {
                    if (obj3 != obj4) {
                        return false;
                    }
                } else if (!(obj3 instanceof C1861370yQe) || !(obj4 instanceof C1861370yQe)) {
                    if ((obj3 instanceof User) && (obj4 instanceof User)) {
                        return Intrinsics.areEqual(obj3, obj4);
                    }
                    if (!(obj3 instanceof C1859870yOE) || !(obj4 instanceof C1859870yOE)) {
                        return false;
                    }
                }
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Object obj3 = oldList.get(i);
                Object obj4 = newList.get(i2);
                if ((obj3 instanceof InterfaceC1857730yKm) && (obj4 instanceof InterfaceC1857730yKm)) {
                    return Intrinsics.areEqual(((InterfaceC1857730yKm) obj4).getId(), ((InterfaceC1857730yKm) obj3).getId());
                }
                if ((obj3 instanceof C1861370yQe) && (obj4 instanceof C1861370yQe)) {
                    return true;
                }
                if ((obj3 instanceof User) && (obj4 instanceof User)) {
                    return Intrinsics.areEqual(((User) obj3).getUid(), ((User) obj4).getUid());
                }
                if ((obj3 instanceof C1859870yOE) && (obj4 instanceof C1859870yOE)) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:121:0x01d7  */
            /* JADX WARN: Removed duplicated region for block: B:124:0x01e1  */
            /* JADX WARN: Removed duplicated region for block: B:127:0x01ea  */
            /* JADX WARN: Removed duplicated region for block: B:130:0x01f4  */
            /* JADX WARN: Removed duplicated region for block: B:133:0x0231  */
            /* JADX WARN: Removed duplicated region for block: B:144:0x0263  */
            /* JADX WARN: Removed duplicated region for block: B:147:0x026b  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
            /* JADX WARN: Removed duplicated region for block: B:328:0x05db  */
            /* JADX WARN: Removed duplicated region for block: B:329:0x05df  */
            /* JADX WARN: Removed duplicated region for block: B:330:0x05e3  */
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object getChangePayload(int r34, int r35) {
                /*
                    Method dump skipped, instructions count: 1592
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1860700yPZ.getChangePayload(int, int):java.lang.Object");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        int i;
        if (((IMConversation) obj2).getLastHintMsgTime() - ((IMConversation) obj).getLastHintMsgTime() > 0) {
            i = 1;
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        final List oldList = (List) obj;
        final List newList = (List) obj2;
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        return new DiffUtil.Callback() { // from class: X.0yDi
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return newList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return oldList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                Object obj3 = oldList.get(i);
                Object obj4 = newList.get(i2);
                if (!(obj3 instanceof C1853330yDg) || !(obj4 instanceof C1853330yDg) || obj3 != obj4) {
                    return false;
                }
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Object obj3 = oldList.get(i);
                Object obj4 = newList.get(i2);
                if ((obj3 instanceof C1853330yDg) && (obj4 instanceof C1853330yDg)) {
                    return Intrinsics.areEqual(((C1853330yDg) obj4).LIZ, ((C1853330yDg) obj3).LIZ);
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                Object obj3 = oldList.get(i);
                Object obj4 = newList.get(i2);
                if ((obj3 instanceof C1853330yDg) && (obj4 instanceof C1853330yDg)) {
                    ArrayList arrayList = new ArrayList();
                    C1853330yDg c1853330yDg = (C1853330yDg) obj3;
                    C1853330yDg c1853330yDg2 = (C1853330yDg) obj4;
                    if (!Intrinsics.areEqual(c1853330yDg.LJ, c1853330yDg2.LJ)) {
                        IMLog iMLog = IMLog.LIZ;
                        arrayList.add(C1853390yDm.LIZ);
                    }
                    if (!Intrinsics.areEqual(c1853330yDg.LJFF, c1853330yDg2.LJFF)) {
                        IMLog iMLog2 = IMLog.LIZ;
                        arrayList.add(C1853370yDk.LIZ);
                    }
                    if (c1853330yDg.LJII != c1853330yDg2.LJII) {
                        IMLog iMLog3 = IMLog.LIZ;
                        arrayList.add(C1853380yDl.LIZ);
                    }
                    if (c1853330yDg.LJI != c1853330yDg2.LJI) {
                        IMLog iMLog4 = IMLog.LIZ;
                        arrayList.add(C1853400yDn.LIZ);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("msg_split getChangePayload result = ");
                    sb.append(arrayList.size());
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    return arrayList;
                }
                IMLog iMLog5 = IMLog.LIZ;
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        AbstractC1840860xtZ clickTitleType = (AbstractC1840860xtZ) obj;
        InterfaceC1838970xqW interfaceC1838970xqW = (InterfaceC1838970xqW) obj2;
        Intrinsics.checkNotNullParameter(clickTitleType, "clickTitleType");
        if (clickTitleType instanceof C1840930xtg) {
            C1839930xs4.LIZJ("show", interfaceC1838970xqW);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        int type;
        InterfaceC1864910yWM interfaceC1864910yWM = (InterfaceC1864910yWM) obj;
        InterfaceC1864910yWM interfaceC1864910yWM2 = (InterfaceC1864910yWM) obj2;
        if (interfaceC1864910yWM == null) {
            type = 1;
        } else if (interfaceC1864910yWM2 == null) {
            type = -1;
        } else {
            type = interfaceC1864910yWM.getType() - interfaceC1864910yWM2.getType();
        }
        return Integer.valueOf(type);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        int iCompareTo;
        C1852440yCF c1852440yCF = (C1852440yCF) obj;
        C1852440yCF c1852440yCF2 = (C1852440yCF) obj2;
        int i = c1852440yCF.LIZIZ;
        int i2 = c1852440yCF2.LIZIZ;
        if (i == i2) {
            iCompareTo = c1852440yCF.LIZ.compareTo(c1852440yCF2.LIZ);
        } else {
            iCompareTo = i2 - i;
        }
        return Integer.valueOf(iCompareTo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        IMConversation iMConversation;
        String groupLimitDetail;
        IMContact iMContact = (IMContact) obj;
        if (!(iMContact instanceof IMConversation) || (iMConversation = (IMConversation) iMContact) == null || (groupLimitDetail = iMConversation.getGroupLimitDetail()) == null) {
            return "";
        }
        return groupLimitDetail;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new GroupDissolveBlock(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new GroupChatMemberListBlock(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        C0FQ7 uiData = (C0FQ7) obj;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return new GroupInformationBlock(uiData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        String str = (String) obj2;
        IXrFloatWindow iXrFloatWindow = XrCallingFloatWindowController.b;
        if (iXrFloatWindow != null) {
            iXrFloatWindow.onFloatingUiEvent(IXrFloatWindow.FloatingUIEvent.UPDATE_FORBID_REGIONS.getValue(), C1822290xPc.LIZ(XQContextImpl.LJIIIIZZ().LJ()), str);
        }
        XrCallingFloatWindowController.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        int i;
        Message o1 = (Message) obj;
        Message o2 = (Message) obj2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        if (o1.getCreatedAt() > o2.getCreatedAt()) {
            i = -1;
        } else {
            i = 1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        List it = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1838950xqU interfaceC1838950xqUCreate = C1838840xqJ.LIZIZ.create();
        C1838280xpP c1838280xpP = new C1838280xpP();
        c1838280xpP.LJIILIIL = ABTestSelectPanelUIRefactor.LIZ();
        CreateGroupParams createGroupParamsLIZ = c1838280xpP.LIZ();
        ChatEnterParams chatEnterParams = new ChatEnterParams();
        chatEnterParams.setEnterChatWithFloatMode(false);
        it.add(C1838960xqV.LIZIZ(interfaceC1838950xqUCreate, createGroupParamsLIZ, null, chatEnterParams, zBooleanValue, null, 18));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        int iLIZ;
        InterfaceC1857390yKE interfaceC1857390yKE = (InterfaceC1857390yKE) obj;
        InterfaceC1857390yKE interfaceC1857390yKE2 = (InterfaceC1857390yKE) obj2;
        long sort = interfaceC1857390yKE2.getSort() - interfaceC1857390yKE.getSort();
        if (sort == 0) {
            iLIZ = interfaceC1857390yKE.LIZ() - interfaceC1857390yKE2.LIZ();
        } else if (sort > 0) {
            iLIZ = 1;
        } else {
            iLIZ = -1;
        }
        return Integer.valueOf(iLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        final InterfaceC1823350xRK operationRequest = (InterfaceC1823350xRK) obj;
        final Function2 function2 = (Function2) obj2;
        Intrinsics.checkNotNullParameter(operationRequest, "operationRequest");
        AbstractC1816510xGI<ResultData<OperationResponse>> abstractC1816510xGI = new AbstractC1816510xGI<ResultData<OperationResponse>>() { // from class: X.0xQG
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(false);
            }

            @Override // X.AbstractC1816510xGI, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onSuccess(Object obj3, List list) {
                Function2<FrequencyController.SendState, Object, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(FrequencyController.SendState.STATE_SUCCESS, operationRequest);
                }
            }

            @Override // X.AbstractC1816510xGI, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                super.onError(errorData, list);
                Function2<FrequencyController.SendState, Object, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(FrequencyController.SendState.STATE_FAIL, Integer.valueOf(errorData.LIZ));
                }
            }
        };
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operation ");
        sb.append(operationRequest);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", StringBuilderCache.release(sb), null, 4);
        XrWsHttpMixManager xrWsHttpMixManager = XrWsHttpMixManager.LIZ;
        int i = OpWsPSM.LIZLLL;
        OpWsPSM.WsRequestMethod wsRequestMethod = OpWsPSM.WsRequestMethod.OPERATION;
        if (XrWsHttpMixManager.LIZ(i, wsRequestMethod.getMETHOD())) {
            XrWsHttpMixManager.LIZ.LJIIJ(operationRequest, i, wsRequestMethod.getMETHOD(), abstractC1816510xGI, true);
        } else {
            Lazy lazy = XQNetworkUtils.LIZ;
            XQNetworkUtils.LJFF(RtcConfig.LJIILIIL, "/maya/interaction/operate/v1/", new ArrayList(), operationRequest, abstractC1816510xGI, new TypeToken<ResultData<OperationResponse>>() { // from class: X.0xG4
            }.getType(), false, 192);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS449S0000000_36 aFLambdaS449S0000000_36, Object obj, Object obj2) {
        View view = (View) obj;
        SettingBottomPushSwitchDialog dialog = (SettingBottomPushSwitchDialog) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        JumpRingToneParams jumpRingToneParams = new JumpRingToneParams(null, XrMobRingToneEnterFrom.SETTING_CHAT_AND_CALL.getValue(), XrMobRingToneEnterMethod.CALL_RINGTONE_SET_CELL.getValue(), "", "", "");
        Hive.INSTANCE.getClass();
        IXrRingToneService iXrRingToneService = (IXrRingToneService) Hive.LIZIZ(IXrRingToneService.class);
        if (iXrRingToneService != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iXrRingToneService.LIZ(IMExtensionsKt.asFragmentActivity(context), jumpRingToneParams);
        }
        return Unit.INSTANCE;
    }
}
