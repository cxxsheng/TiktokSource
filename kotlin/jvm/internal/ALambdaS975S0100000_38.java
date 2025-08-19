package kotlin.jvm.internal;

import X.AbstractC19320210bV;
import X.C098S;
import X.C102Z;
import X.C10BA;
import X.C10F3;
import X.C10F9;
import X.C10FQ;
import X.C10JY;
import X.C10TK;
import X.C10TL;
import X.C116B;
import X.C11ET;
import X.C1501905na;
import X.C1675190taM;
import X.C1920070zxK;
import X.C192214101p;
import X.C192285104i;
import X.C19269910Kg;
import X.C19279810Ob;
import X.C19320310bW;
import X.C19360210hx;
import X.C19363210iR;
import X.C19366110iu;
import X.C19366910j2;
import X.C19412110qK;
import X.C2262441DaB;
import X.C415500GAv;
import X.C818910Vxe;
import X.InterfaceC19255510Es;
import X.InterfaceC19367210j5;
import Y.ACListenerS18S0200000_4;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailFeedVideoPresenter;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailFloatEntrancePresenter;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.RecCardFollowButtonView;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.RecCardFriendButtonView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.contact.synccontactnames.SyncContactFriendNamesServiceImpl;
import com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesDialogFragment;
import com.ss.android.ugc.aweme.discover.ui.NoticeView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.presenter.RecommendMateVideoPositiveButtonText;
import com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.mate.add.MateButtonStyle;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.PadChannelGridFilterPageFragment;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.api.ProfileLikePrivacyConfigApi;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.LiveAnchorInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.subtab.SubTabItemDataWrapper;
import com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectTabVideoFragment;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabPublishGuideComponent;
import com.ss.android.ugc.aweme.profile.tab2.vh.components.WaterFallUserInfoComponent;
import com.ss.android.ugc.aweme.profile.ui.CardEntryEditActivity;
import com.ss.android.ugc.aweme.profile.util.CardEntriesMob;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserHorizontalUserItemView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.setting.ui.widget.NotSeeHimPostPanel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public class ALambdaS975S0100000_38 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(C192285104i c192285104i, int i) {
        super(2);
        this.$t = i;
        this.l0 = c192285104i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(C10F3 c10f3, int i) {
        super(2);
        this.$t = i;
        this.l0 = c10f3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(View view, int i) {
        super(2);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(LearningBookDetailFeedVideoPresenter learningBookDetailFeedVideoPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = learningBookDetailFeedVideoPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(RecCardFollowButtonView recCardFollowButtonView, int i) {
        super(2);
        this.$t = i;
        this.l0 = recCardFollowButtonView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(RecCardFriendButtonView recCardFriendButtonView, int i) {
        super(2);
        this.$t = i;
        this.l0 = recCardFriendButtonView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(SyncContactFriendNamesServiceImpl syncContactFriendNamesServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = syncContactFriendNamesServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(SelfFollowerRelationFragment selfFollowerRelationFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = selfFollowerRelationFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(MateButton mateButton, int i) {
        super(2);
        this.$t = i;
        this.l0 = mateButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(PadChannelGridFilterPageFragment padChannelGridFilterPageFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = padChannelGridFilterPageFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(ProfileBannerAdapter profileBannerAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = profileBannerAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(CollectTabVideoFragment collectTabVideoFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = collectTabVideoFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(PostTabPublishGuideComponent postTabPublishGuideComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = postTabPublishGuideComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(WaterFallUserInfoComponent waterFallUserInfoComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = waterFallUserInfoComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(CardEntryEditActivity cardEntryEditActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = cardEntryEditActivity;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS975S0100000_38(List list, List<Item> list2) {
        super(2);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(BaseMyProfileGuideWidget baseMyProfileGuideWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseMyProfileGuideWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(SyncContactFriendNamesDialogFragment syncContactFriendNamesDialogFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = syncContactFriendNamesDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(LearningBookDetailFloatEntrancePresenter learningBookDetailFloatEntrancePresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = learningBookDetailFloatEntrancePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(RecUserHorizontalUserItemView recUserHorizontalUserItemView, int i) {
        super(2);
        this.$t = i;
        this.l0 = recUserHorizontalUserItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(NoticeView noticeView, int i) {
        super(2);
        this.$t = i;
        this.l0 = noticeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(BasePadGridTabFragment basePadGridTabFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = basePadGridTabFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS975S0100000_38(CollectTabParentFragment collectTabParentFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = collectTabParentFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((List) aLambdaS975S0100000_38.l0).add(obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        ProfileBannerAdapter profileBannerAdapter = (ProfileBannerAdapter) aLambdaS975S0100000_38.l0;
        boolean z = true;
        if (profileBannerAdapter.getCount() <= 1) {
            z = false;
        }
        profileBannerAdapter.LJJI(str, zBooleanValue, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        ProfileBannerAdapter profileBannerAdapter = (ProfileBannerAdapter) aLambdaS975S0100000_38.l0;
        boolean z = true;
        if (profileBannerAdapter.getCount() <= 1) {
            z = false;
        }
        profileBannerAdapter.LJJI(str, zBooleanValue, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        FeedItemList feedItemList = (FeedItemList) obj2;
        Intrinsics.checkNotNullParameter((C415500GAv) obj, "<unused var>");
        C2262441DaB c2262441DaB = ((CollectTabVideoFragment) aLambdaS975S0100000_38.l0).A;
        if (c2262441DaB != null) {
            c2262441DaB.handleResponse(feedItemList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        Throwable e = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((C415500GAv) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(e, "e");
        C2262441DaB c2262441DaB = ((CollectTabVideoFragment) aLambdaS975S0100000_38.l0).A;
        if (c2262441DaB != null) {
            c2262441DaB.handleException(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        ((PostTabPublishGuideComponent) aLambdaS975S0100000_38.l0).jx0(((Number) obj).intValue(), (C11ET) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        ((PostTabPublishGuideComponent) aLambdaS975S0100000_38.l0).jx0(((Number) obj).intValue(), (C11ET) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        View loading = (View) obj;
        C10F9 it = (C10F9) obj2;
        Intrinsics.checkNotNullParameter(loading, "$this$loading");
        Intrinsics.checkNotNullParameter(it, "it");
        Function1<View, Unit> function1 = ((C10F3) aLambdaS975S0100000_38.l0).LJFF;
        if (function1 != null) {
            function1.invoke(loading);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        View empty = (View) obj;
        C10F9 it = (C10F9) obj2;
        Intrinsics.checkNotNullParameter(empty, "$this$empty");
        Intrinsics.checkNotNullParameter(it, "it");
        Function1<View, Unit> function1 = ((C10F3) aLambdaS975S0100000_38.l0).LJI;
        if (function1 != null) {
            function1.invoke(empty);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        C10JY c10jy = ((SyncContactFriendNamesDialogFragment) aLambdaS975S0100000_38.l0).selectHelper;
        if (str == null) {
            c10jy.getClass();
        } else {
            if (zBooleanValue) {
                c10jy.LIZIZ.add(str);
            } else {
                c10jy.LIZIZ.remove(str);
            }
            c10jy.LIZ.postValue(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            if (zBooleanValue2) {
                C10BA c10ba = ((BasePadGridTabFragment) aLambdaS975S0100000_38.l0).f11494t;
                if (c10ba != null) {
                    c10ba.resetLoadMoreState();
                }
            } else {
                C10BA c10ba2 = ((BasePadGridTabFragment) aLambdaS975S0100000_38.l0).f11494t;
                if (c10ba2 != null) {
                    c10ba2.LLLLLLLLLL();
                }
            }
        } else {
            C10BA c10ba3 = ((BasePadGridTabFragment) aLambdaS975S0100000_38.l0).f11494t;
            if (c10ba3 != null) {
                c10ba3.LLLLLLZZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            if (zBooleanValue2) {
                C10BA c10ba = ((PadChannelGridFilterPageFragment) aLambdaS975S0100000_38.l0).f11494t;
                if (c10ba != null) {
                    c10ba.resetLoadMoreState();
                }
            } else {
                C10BA c10ba2 = ((PadChannelGridFilterPageFragment) aLambdaS975S0100000_38.l0).f11494t;
                if (c10ba2 != null) {
                    c10ba2.LLLLLLLLLL();
                }
            }
        } else {
            C10BA c10ba3 = ((PadChannelGridFilterPageFragment) aLambdaS975S0100000_38.l0).f11494t;
            if (c10ba3 != null) {
                c10ba3.LLLLLLZZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        View view = (View) obj;
        Aweme data = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            Lazy lazy = PostTabHolderHelper.LIZ;
            PostTabHolderHelper.LIZIZ(data, new ALambdaS312S0300000_38((WaterFallUserInfoComponent) aLambdaS975S0100000_38.l0, view, data, 16), new ALambdaS312S0300000_38((WaterFallUserInfoComponent) aLambdaS975S0100000_38.l0, view, data, 17));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            ((BaseMyProfileGuideWidget) aLambdaS975S0100000_38.l0).getClass();
        } else {
            ((BaseMyProfileGuideWidget) aLambdaS975S0100000_38.l0).LJIIIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        String uid;
        String uid2 = (String) obj;
        String remarkName = (String) obj2;
        Intrinsics.checkNotNullParameter(uid2, "uid");
        Intrinsics.checkNotNullParameter(remarkName, "remarkName");
        RecUserUser recUserUser = ((RecUserHorizontalUserItemView) aLambdaS975S0100000_38.l0).r;
        if (recUserUser != null) {
            uid = recUserUser.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, uid2)) {
            RecUserUser recUserUser2 = ((RecUserHorizontalUserItemView) aLambdaS975S0100000_38.l0).r;
            if (recUserUser2 != null) {
                recUserUser2.setRemarkName(remarkName);
            }
            RecUserHorizontalUserItemView recUserHorizontalUserItemView = (RecUserHorizontalUserItemView) aLambdaS975S0100000_38.l0;
            recUserHorizontalUserItemView.LJII(recUserHorizontalUserItemView.r);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        BottomSheetBehavior<FrameLayout> behavior;
        int top;
        DuxButton duxButton;
        View view = (View) obj;
        ((Number) obj2).floatValue();
        Intrinsics.checkNotNullParameter(view, "view");
        LearningBookDetailFloatEntrancePresenter learningBookDetailFloatEntrancePresenter = (LearningBookDetailFloatEntrancePresenter) aLambdaS975S0100000_38.l0;
        int top2 = view.getTop();
        InterfaceC19255510Es interfaceC19255510Es = learningBookDetailFloatEntrancePresenter.c;
        if (interfaceC19255510Es != null && (behavior = interfaceC19255510Es.getBehavior()) != null && behavior.p == 5) {
            DuxButton duxButton2 = learningBookDetailFloatEntrancePresenter.e;
            if (duxButton2 != null) {
                top = duxButton2.getTop();
            } else {
                top = UserPublishActiveness.INVALID_VALUE;
            }
            if (top <= top2 && (duxButton = learningBookDetailFloatEntrancePresenter.e) != null) {
                ViewExtensionsKt.makeGone(duxButton);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        DuxBasicPanel duxBasicPanel;
        DuxButton duxButton;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        NotSeeHimPostPanel.LIZ = false;
        View view = (View) aLambdaS975S0100000_38.l0;
        if ((view instanceof DuxButton) && (duxButton = (DuxButton) view) != null) {
            duxButton.endLoading();
        }
        if (zBooleanValue && (duxBasicPanel = NotSeeHimPostPanel.LIZIZ) != null) {
            duxBasicPanel.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        View error = (View) obj;
        C10F9 holder = (C10F9) obj2;
        Intrinsics.checkNotNullParameter(error, "$this$error");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Function1<View, Unit> function1 = ((C10F3) aLambdaS975S0100000_38.l0).LJII;
        if (function1 != null) {
            function1.invoke(error);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(error, new ACListenerS18S0200000_4(error, holder, 47));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        Aweme aweme;
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        RecCardFriendButtonView recCardFriendButtonView = (RecCardFriendButtonView) aLambdaS975S0100000_38.l0;
        C19360210hx struct = recCardFriendButtonView.getStruct();
        if (struct != null) {
            aweme = struct.LIZJ;
        } else {
            aweme = null;
        }
        C1675190taM.LJIIJJI(aweme, recCardFriendButtonView.getMobParams().LIZ, "dislike");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        View error = (View) obj;
        C10F9 it = (C10F9) obj2;
        Intrinsics.checkNotNullParameter(error, "$this$error");
        Intrinsics.checkNotNullParameter(it, "it");
        final DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(error, R.id.oms);
        final DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(error, R.id.omr);
        final DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(error, R.id.omq);
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(error, R.id.olp);
        LearningBookDetailFeedVideoPresenter learningBookDetailFeedVideoPresenter = (LearningBookDetailFeedVideoPresenter) aLambdaS975S0100000_38.l0;
        Intrinsics.checkNotNull(duxButton);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS18S0200000_4(duxButton, learningBookDetailFeedVideoPresenter, 46));
        LearningBookDetailFeedVideoPresenter learningBookDetailFeedVideoPresenter2 = (LearningBookDetailFeedVideoPresenter) aLambdaS975S0100000_38.l0;
        MutableLiveData<Integer> mutableLiveData = learningBookDetailFeedVideoPresenter2.g;
        Fragment fragment = learningBookDetailFeedVideoPresenter2.getFragment();
        final LearningBookDetailFeedVideoPresenter learningBookDetailFeedVideoPresenter3 = (LearningBookDetailFeedVideoPresenter) aLambdaS975S0100000_38.l0;
        mutableLiveData.observe(fragment, new C10FQ(new Function1<Integer, Unit>() { // from class: com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailFeedVideoPresenter$buildFluent$1$4$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                Integer num2 = num;
                Context context = null;
                if (num2 != null && num2.intValue() == 0) {
                    duxButton.setTextColor(learningBookDetailFeedVideoPresenter3.a0().LIZJ(R.color.TextPrimary));
                    DuxButton duxButton2 = duxButton;
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    LearningBookDetailFeedVideoPresenter learningBookDetailFeedVideoPresenter4 = learningBookDetailFeedVideoPresenter3;
                    gradientDrawable.setCornerRadius(C1501905na.LIZJ(8.0f));
                    Context context2 = learningBookDetailFeedVideoPresenter4.a0().LIZIZ;
                    if (context2 != null) {
                        context = context2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("whiteThemedContext");
                    }
                    DrawableCompat.setTintList(gradientDrawable, ContextCompat.getColorStateList(context, R.color.__res_0x7f06119d));
                    duxButton2.setForegroundDrawable(gradientDrawable);
                    dmtTextView.setTextColor(learningBookDetailFeedVideoPresenter3.a0().LIZJ(R.color.__res_0x7f060198));
                    dmtTextView2.setTextColor(learningBookDetailFeedVideoPresenter3.a0().LIZJ(R.color.TextPrimary));
                    imageView.setImageDrawable(learningBookDetailFeedVideoPresenter3.a0().LIZLLL(R.drawable.__res_0x7f0841c9));
                } else {
                    duxButton.setTextColor(learningBookDetailFeedVideoPresenter3.a0().LIZ(R.color.TextPrimary));
                    DuxButton duxButton3 = duxButton;
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    LearningBookDetailFeedVideoPresenter learningBookDetailFeedVideoPresenter5 = learningBookDetailFeedVideoPresenter3;
                    gradientDrawable2.setCornerRadius(C1501905na.LIZJ(8.0f));
                    Context context3 = learningBookDetailFeedVideoPresenter5.a0().LIZ;
                    if (context3 != null) {
                        context = context3;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("nightThemedContext");
                    }
                    DrawableCompat.setTintList(gradientDrawable2, ContextCompat.getColorStateList(context, R.color.__res_0x7f06119d));
                    duxButton3.setForegroundDrawable(gradientDrawable2);
                    dmtTextView.setTextColor(learningBookDetailFeedVideoPresenter3.a0().LIZ(R.color.__res_0x7f060198));
                    dmtTextView2.setTextColor(learningBookDetailFeedVideoPresenter3.a0().LIZ(R.color.TextPrimary));
                    imageView.setImageDrawable(learningBookDetailFeedVideoPresenter3.a0().LIZIZ(R.drawable.__res_0x7f0841c9));
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        C19366110iu state = (C19366110iu) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter((InterfaceC19367210j5) obj2, "<unused var>");
        int i = C19366910j2.LIZ[state.LIZIZ.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                ((MateButton) aLambdaS975S0100000_38.l0).setStyle(MateButtonStyle.STYLE_STRONG);
            }
        } else {
            ((MateButton) aLambdaS975S0100000_38.l0).setStyle(MateButtonStyle.STYLE_STRONG);
            ((MateButton) aLambdaS975S0100000_38.l0).setText((String) RecommendMateVideoPositiveButtonText.LIZ.getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        View empty = (View) obj;
        C10F9 it = (C10F9) obj2;
        Intrinsics.checkNotNullParameter(empty, "$this$empty");
        Intrinsics.checkNotNullParameter(it, "it");
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(empty, R.id.omr);
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(empty, R.id.omq);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(empty, R.id.olo);
        LearningBookDetailFeedVideoPresenter learningBookDetailFeedVideoPresenter = (LearningBookDetailFeedVideoPresenter) aLambdaS975S0100000_38.l0;
        learningBookDetailFeedVideoPresenter.g.observe(learningBookDetailFeedVideoPresenter.getFragment(), new C10FQ(new ALambdaS115S0400000_38(dmtTextView, (LearningBookDetailFeedVideoPresenter) aLambdaS975S0100000_38.l0, dmtTextView2, imageView, 1)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        boolean zIsGlobalSwitch;
        LiveAnchorInfo liveAnchorInfo;
        ILive live;
        LiveAnchorInfo liveAnchorInfo2;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        User user = (User) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        FunctoolsKt.LIZIZ(selectSubscribe);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showSetLiveForenotice isGlobalSwitch:");
        if (user != null && (liveAnchorInfo2 = user.getLiveAnchorInfo()) != null) {
            zIsGlobalSwitch = liveAnchorInfo2.isGlobalSwitch();
        } else {
            zIsGlobalSwitch = false;
        }
        sb.append(zIsGlobalSwitch);
        StringBuilderCache.release(sb);
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        IAnnouncementService iAnnouncementServiceAnnouncementService = null;
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
            iAnnouncementServiceAnnouncementService = live.announcementService();
        }
        if (user != null && (liveAnchorInfo = user.getLiveAnchorInfo()) != null && liveAnchorInfo.isGlobalSwitch() && iAnnouncementServiceAnnouncementService != null && !iAnnouncementServiceAnnouncementService.enable()) {
            NoticeView noticeView = (NoticeView) aLambdaS975S0100000_38.l0;
            if (Intrinsics.areEqual(noticeView.getTag(R.id.u0a), Boolean.TRUE)) {
                noticeView.setTag(R.id.u0a, Boolean.FALSE);
                noticeView.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        Aweme aweme;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (!zBooleanValue && ((RecCardFollowButtonView) aLambdaS975S0100000_38.l0).getUser() != null) {
            Function1<Boolean, Unit> swapListener = ((RecCardFollowButtonView) aLambdaS975S0100000_38.l0).getSwapListener();
            if (swapListener != null) {
                swapListener.invoke(Boolean.TRUE);
            }
            RecCardFollowButtonView recCardFollowButtonView = (RecCardFollowButtonView) aLambdaS975S0100000_38.l0;
            C19360210hx struct = recCardFollowButtonView.getStruct();
            if (struct != null) {
                aweme = struct.LIZJ;
            } else {
                aweme = null;
            }
            C1675190taM.LJIIJJI(aweme, recCardFollowButtonView.getMobParams().LIZ, "dislike");
            Function0<Unit> mActionListener = ((RecCardFollowButtonView) aLambdaS975S0100000_38.l0).getMActionListener();
            if (mActionListener != null) {
                mActionListener.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        boolean z;
        C192214101p c192214101p = (C192214101p) obj;
        List list = (List) obj2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch callback: ");
        if (c192214101p != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.i("sync_contact_names", StringBuilderCache.release(sb));
        SyncContactFriendNamesServiceImpl syncContactFriendNamesServiceImpl = (SyncContactFriendNamesServiceImpl) aLambdaS975S0100000_38.l0;
        syncContactFriendNamesServiceImpl.LJ = c192214101p;
        C116B c116b = (C116B) syncContactFriendNamesServiceImpl.LJIIIIZZ.getValue();
        if (c116b != null) {
            c116b.LIZJ.clear();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    c116b.LIZJ.put(it.next(), Boolean.FALSE);
                }
            }
            c116b.LIZIZ();
        }
        if (c192214101p == null) {
            ((SyncContactFriendNamesServiceImpl) aLambdaS975S0100000_38.l0).LIZLLL();
        } else {
            ((SyncContactFriendNamesServiceImpl) aLambdaS975S0100000_38.l0).LIZIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS975S0100000_38 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            java.lang.Number r6 = (java.lang.Number) r6
            int r4 = r6.intValue()
            X.1106 r7 = (X.AnonymousClass1106) r7
            java.lang.String r0 = "any"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment r0 = (com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment) r0
            com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel r0 = r0.SV()
            java.util.List r1 = r0.el1()
            r3 = 0
            r2 = 1
            if (r1 == 0) goto L30
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L30
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L75
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L75
        L30:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment r0 = (com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment) r0
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r0.getStatusView()
            r0.reset()
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r3] = r7
            java.util.List r4 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment r0 = (com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment) r0
            boolean r0 = r0.NV()
            if (r0 == 0) goto L67
            X.0XKX r3 = new X.0XKX
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment r0 = (com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment) r0
            boolean r2 = r0.CV()
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment r0 = (com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment) r0
            java.lang.String r1 = r0.VV()
            r0 = 11
            r3.<init>(r0, r2, r1)
            r4.add(r3)
        L67:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment r0 = (com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment) r0
            com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel r0 = r0.SV()
            r0.Al1(r4)
        L72:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L75:
            java.util.Iterator r1 = r1.iterator()
        L79:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L30
            java.lang.Object r0 = r1.next()
            boolean r0 = r0 instanceof X.C0XKX
            if (r0 != 0) goto L79
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment r0 = (com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment) r0
            com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel r0 = r0.SV()
            r0.sl1(r4, r7)
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS975S0100000_38.invoke$12(kotlin.jvm.internal.ALambdaS975S0100000_38, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        TabLayout.Tab tab = (TabLayout.Tab) obj;
        SubTabItemDataWrapper tabInfo = (SubTabItemDataWrapper) obj2;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        int i = tabInfo.LIZ().LIZ;
        CollectionType collectionType = CollectionType.FavoriteFollowedCollectionType;
        if (i == collectionType.getClientType()) {
            CollectTabParentFragment collectTabParentFragment = (CollectTabParentFragment) aLambdaS975S0100000_38.l0;
            C19279810Ob c19279810Ob = collectTabParentFragment.S;
            int i2 = tabInfo.LIZ().LIZ;
            if (i2 == collectionType.getClientType()) {
                collectTabParentFragment.P.put(collectionType, Boolean.TRUE);
                ProfileDotManager.a.LJJIJIIJIL("collect_follow_folder", ProfileDotBusiness.COLLECT_TAB, c19279810Ob);
                if (C098S.LIZIZ(collectTabParentFragment.Q.get(collectionType)) || collectTabParentFragment.OV()) {
                    collectTabParentFragment.Q.put(collectionType, Boolean.FALSE);
                    collectTabParentFragment.SV(collectionType);
                }
            } else {
                CollectionType collectionType2 = CollectionType.MixCollectionType;
                if (i2 == collectionType2.getClientType()) {
                    collectTabParentFragment.P.put(collectionType2, Boolean.TRUE);
                    ProfileDotManager.a.LJJIJIIJIL("collect_compilation", ProfileDotBusiness.COMPILATION_TAB, c19279810Ob);
                    if (C098S.LIZIZ(collectTabParentFragment.Q.get(collectionType2)) || collectTabParentFragment.OV()) {
                        collectTabParentFragment.Q.put(collectionType2, Boolean.FALSE);
                        collectTabParentFragment.SV(collectionType2);
                    }
                }
            }
        } else {
            CollectionType.MixCollectionType.getClientType();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        String str;
        String str2;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        CollectTabParentFragment collectTabParentFragment = (CollectTabParentFragment) aLambdaS975S0100000_38.l0;
        List<SubTabItemDataWrapper> value = collectTabParentFragment.JV().LIZJ.getValue();
        if (value != null && collectTabParentFragment.f11856O.size() < value.size() && iIntValue <= iIntValue2) {
            while (true) {
                if (!collectTabParentFragment.f11856O.contains(Integer.valueOf(iIntValue)) && iIntValue >= 0 && iIntValue < value.size()) {
                    SubTabItemDataWrapper subTabItemDataWrapper = value.get(iIntValue);
                    C19269910Kg c19269910Kg = CollectionType.Companion;
                    int i = subTabItemDataWrapper.LIZ().LIZ;
                    c19269910Kg.getClass();
                    CollectionType collectionTypeLIZ = C19269910Kg.LIZ(i);
                    boolean zPV = collectTabParentFragment.PV(collectionTypeLIZ);
                    String tabKeyWord = collectionTypeLIZ.getTabKeyWord();
                    if (collectTabParentFragment.f11857m) {
                        str = "personal_homepage";
                    } else {
                        str = "others_homepage";
                    }
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("enter_from", str);
                    eventMapBuilder.appendParam("tab_name", tabKeyWord);
                    if (zPV) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    eventMapBuilder.appendParam("is_red_dot", str2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_personal_collection_second_tab", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment", "com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment", "mobChildTabShow", "(Ljava/lang/String;Z)V", "0");
                    collectTabParentFragment.f11856O.add(Integer.valueOf(iIntValue));
                }
                if (iIntValue == iIntValue2) {
                    break;
                }
                iIntValue++;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        List<CardEntry> newList;
        List<CardEntry> oldList;
        int i;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        CardEntryEditActivity cardEntryEditActivity = (CardEntryEditActivity) aLambdaS975S0100000_38.l0;
        cardEntryEditActivity.a4();
        C19412110qK c19412110qK = cardEntryEditActivity.g;
        if (c19412110qK != null) {
            newList = c19412110qK.LLLLJI();
        } else {
            newList = CollectionsKt__CollectionsKt.emptyList();
        }
        C19412110qK c19412110qK2 = cardEntryEditActivity.g;
        if (c19412110qK2 == null || (oldList = c19412110qK2.d) == null) {
            oldList = CollectionsKt__CollectionsKt.emptyList();
        }
        C19412110qK c19412110qK3 = cardEntryEditActivity.g;
        if (c19412110qK3 != null) {
            i = c19412110qK3.k;
        } else {
            i = 0;
        }
        Intrinsics.checkNotNullParameter(newList, "newList");
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        int size = newList.size();
        C1920070zxK c1920070zxKLIZ = CardEntriesMob.LIZ(newList, oldList);
        List<CardEntry> list = c1920070zxKLIZ.LIZ;
        List<CardEntry> list2 = c1920070zxKLIZ.LIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("show_service_cnt", size);
        eventMapBuilderNewBuilder.appendParam("show_service_name", CardEntriesMob.LIZJ(newList));
        eventMapBuilderNewBuilder.appendParam("show_service_id", CardEntriesMob.LIZIZ(newList));
        eventMapBuilderNewBuilder.appendParam("change_cnt", size - oldList.size());
        eventMapBuilderNewBuilder.appendParam("if_change_order", i);
        eventMapBuilderNewBuilder.appendParam("add_service_name", CardEntriesMob.LIZJ(list));
        eventMapBuilderNewBuilder.appendParam("delete_service_name", CardEntriesMob.LIZJ(list2));
        eventMapBuilderNewBuilder.appendParam("before_service_name", CardEntriesMob.LIZJ(oldList));
        eventMapBuilderNewBuilder.appendParam("before_service_id", CardEntriesMob.LIZIZ(oldList));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_save_expand_service_edit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "mobServiceConfirmSave", "(Ljava/util/List;Ljava/util/List;I)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (Intrinsics.areEqual((Boolean) obj2, Boolean.TRUE)) {
            BaseMyProfileGuideWidget baseMyProfileGuideWidget = (BaseMyProfileGuideWidget) aLambdaS975S0100000_38.l0;
            baseMyProfileGuideWidget.getClass();
            Integer cache = C818910Vxe.LIZ.LJIILLIIL().getCache();
            if (cache != null && cache.intValue() == 0 && AccountProxyService.userService().getCurUser() != null && !C19363210iR.LIZIZ.LJFF()) {
                String str = C10TL.LIZIZ;
                C10TK.LIZ().getClass();
                if (!ABManager.getInstance().getBooleanValue(true, "profile_favorite_privacy_debug", 31744, false) && !(!r1.LIZ.getBoolean("profile_guide_like_had_shown_for_style_a", false))) {
                    baseMyProfileGuideWidget.LJI().Zk1(AFLambdaS413S0000000_53.get$arr$(315));
                } else if (ABManager.getInstance().getBooleanValue(true, "profile_favorite_privacy_debug", 31744, false)) {
                    baseMyProfileGuideWidget.LJII(false);
                } else {
                    ProfileLikePrivacyConfigApi.LIZ.getClass();
                    ((ProfileLikePrivacyConfigApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ProfileLikePrivacyConfigApi.class)).getProfileLikePrivacyConfig().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS105S0110000_38(baseMyProfileGuideWidget, false, 21), 131), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(baseMyProfileGuideWidget, 790), 131));
                }
            } else {
                baseMyProfileGuideWidget.LJI().Zk1(AFLambdaS413S0000000_53.get$arr$(314));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS975S0100000_38 aLambdaS975S0100000_38, Object obj, Object obj2) throws Throwable {
        KeyEvent.Callback statusView;
        DmtStatusView dmtStatusView;
        DmtStatusView dmtStatusView2;
        ViewGroup.LayoutParams layoutParams;
        RecyclerView.ViewHolder footer = (RecyclerView.ViewHolder) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        Intrinsics.checkNotNullParameter(footer, "footer");
        C192285104i c192285104i = (C192285104i) aLambdaS975S0100000_38.l0;
        AbstractC19320210bV abstractC19320210bV = c192285104i.b.LJ.LJIILL;
        abstractC19320210bV.getClass();
        TextView textView = null;
        Context context = null;
        if (abstractC19320210bV instanceof C19320310bW) {
            View view = footer.itemView;
            if (view instanceof DmtStatusView) {
                dmtStatusView2 = (DmtStatusView) view;
                if (dmtStatusView2 != null && (layoutParams = dmtStatusView2.getLayoutParams()) != null) {
                    if (!Intrinsics.areEqual(c192285104i.b.LIZJ, C102Z.LIZ)) {
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 186.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        layoutParams.height = c192285104i.b.LJ.LJIILJJIL.LIZ.getHeight();
                        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView2, layoutParams);
                }
            } else {
                dmtStatusView2 = null;
            }
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2cc6, viewGroup, false);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof DmtTextView) && dmtStatusView2 != null) {
                DmtStatusView.Builder builderNewBuilder = dmtStatusView2.newBuilder();
                builderNewBuilder.setEmptyView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                dmtStatusView2.setBuilder(builderNewBuilder);
            }
        } else {
            int i = c192285104i.b.LJ.LIZIZ;
            View view2 = footer.itemView;
            if ((view2 instanceof DmtStatusView) && (dmtStatusView = (DmtStatusView) view2) != null) {
                statusView = dmtStatusView.getStatusView(1);
            } else {
                statusView = null;
            }
            if (statusView instanceof TextView) {
                textView = (TextView) statusView;
            }
            if (i != 1) {
                if (i == 2 && textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060097));
                }
            } else if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextReverse3));
            }
        }
        return Unit.INSTANCE;
    }
}
