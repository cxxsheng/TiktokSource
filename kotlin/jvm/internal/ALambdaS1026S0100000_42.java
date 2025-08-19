package kotlin.jvm.internal;

import X.C15YU;
import X.C20529815Ev;
import X.C20631515hW;
import X.C20632815hj;
import X.C345401Fp;
import X.C559490LqC;
import X.InterfaceC20812516Po;
import X.InterfaceC20812616Pp;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECExternalViewGroupAction;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalViewGroup;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment;
import com.bytedance.android.livesdk.livecommerce.room.widgets.start_live.StartLivePromotionButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailActivity;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailPerformanceMonitorKt;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TageDetailHeaderFragment;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailVM;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.view.TagDetailCollectionButton;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.PromoteFollowInnerPushWidgetNB;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.CommentTabUgcFlowFeedView;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.story.api.model.AwemeWithComment;
import com.ss.android.ugc.aweme.story.api.model.LogPbBean;
import com.ss.android.ugc.aweme.story.api.model.UserStory;
import com.ss.android.ugc.aweme.story.feed.model.LifeOneUserModel;
import com.ss.android.ugc.aweme.story.repo.storydetail.UserStoryRepository;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class ALambdaS1026S0100000_42 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1026S0100000_42(LiveFlashNewFragment liveFlashNewFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = liveFlashNewFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1026S0100000_42(TageDetailHeaderFragment tageDetailHeaderFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = tageDetailHeaderFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1026S0100000_42(PromoteFollowInnerPushWidgetNB promoteFollowInnerPushWidgetNB, int i) {
        super(3);
        this.$t = i;
        this.l0 = promoteFollowInnerPushWidgetNB;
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
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1026S0100000_42(CommentTabUgcFlowFeedView commentTabUgcFlowFeedView, int i) {
        super(3);
        this.$t = i;
        this.l0 = commentTabUgcFlowFeedView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1026S0100000_42(Function1 function1, Function1<? super V, ? extends V1> function12) {
        super(3);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1026S0100000_42(GoodsDetailBizContainerFragment goodsDetailBizContainerFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = goodsDetailBizContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1026S0100000_42(UserStoryRepository userStoryRepository, int i) {
        super(3);
        this.$t = i;
        this.l0 = userStoryRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1026S0100000_42(TagDetailActivity tagDetailActivity, int i) {
        super(3);
        this.$t = i;
        this.l0 = tagDetailActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1026S0100000_42(com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment goodsDetailBizContainerFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = goodsDetailBizContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1026S0100000_42(Function2 function2, Function2<? super V1, ? super V, ? extends V1> function22) {
        super(3);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1026S0100000_42(StartLivePromotionButton startLivePromotionButton, int i) {
        super(3);
        this.$t = i;
        this.l0 = startLivePromotionButton;
    }

    public static final Object invoke$3(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        if (obj2 != null && obj3 != null) {
            return ((Function2) aLambdaS1026S0100000_42.l0).invoke(obj3, obj2);
        }
        return obj3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        String event = (String) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = ((com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment) aLambdaS1026S0100000_42.l0).LLLZZIL();
        interfaceC20812616PpLLLZZIL.LJFF(event, (String) obj3, (Map) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        String event = (String) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = ((com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment) aLambdaS1026S0100000_42.l0).LLLZZIL();
        interfaceC20812616PpLLLZZIL.LJFF(event, (String) obj3, (Map) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        List listEmptyList;
        List list = (List) obj3;
        if (obj2 != null) {
            Function1 function1 = (Function1) aLambdaS1026S0100000_42.l0;
            if (list == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                listEmptyList = list;
            }
            List listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends Object>) listEmptyList, function1.invoke(obj2));
            if (listPlus != null) {
                return listPlus;
            }
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        String event = (String) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC20812516Po interfaceC20812516PoLLLZZIL = ((GoodsDetailBizContainerFragment) aLambdaS1026S0100000_42.l0).LLLZZIL();
        interfaceC20812516PoLLLZZIL.LJFF(event, (String) obj3, (Map) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        String event = (String) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC20812516Po interfaceC20812516PoLLLZZIL = ((GoodsDetailBizContainerFragment) aLambdaS1026S0100000_42.l0).LLLZZIL();
        interfaceC20812516PoLLLZZIL.LJFF(event, (String) obj3, (Map) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        Context context = (Context) obj;
        LiveFlashViewModel liveFlashViewModel = (LiveFlashViewModel) obj2;
        String imagePath = (String) obj3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveFlashViewModel, "liveFlashViewModel");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        ((LiveFlashNewFragment) aLambdaS1026S0100000_42.l0).flashHelper = new C15YU(context, liveFlashViewModel, imagePath);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        boolean z;
        IECExternalViewGroup viewGroup = (IECExternalViewGroup) obj;
        IECExternalView iECExternalView = (IECExternalView) obj2;
        ECExternalViewGroupAction action = (ECExternalViewGroupAction) obj3;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(action, "action");
        if (iECExternalView != null && !Intrinsics.areEqual(iECExternalView, (StartLivePromotionButton) aLambdaS1026S0100000_42.l0) && Intrinsics.areEqual(viewGroup, viewGroup)) {
            StartLivePromotionButton startLivePromotionButton = (StartLivePromotionButton) aLambdaS1026S0100000_42.l0;
            if (action == ECExternalViewGroupAction.Add) {
                z = true;
            } else {
                z = false;
            }
            startLivePromotionButton.h.setValue(startLivePromotionButton, StartLivePromotionButton.j[1], Boolean.valueOf(z));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        if (view instanceof DuxTextView) {
            PromoteFollowInnerPushWidgetNB promoteFollowInnerPushWidgetNB = (PromoteFollowInnerPushWidgetNB) aLambdaS1026S0100000_42.l0;
            promoteFollowInnerPushWidgetNB.f = (DuxTextView) view;
            int i = promoteFollowInnerPushWidgetNB.b;
            if (i == 0) {
                promoteFollowInnerPushWidgetNB.c.invoke(view);
            } else if (i == 1) {
                promoteFollowInnerPushWidgetNB.doAction(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PoiUgcFeedItem feedItem = (PoiUgcFeedItem) obj2;
        ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        if (!zBooleanValue ? !feedItem.getHasContentBuriedByRequestUser() : !feedItem.getHasContentDiggedByRequestUser()) {
            C559490LqC.LIZIZ(20L);
        }
        ((CommentTabUgcFlowFeedView) aLambdaS1026S0100000_42.l0).LJJLI(feedItem, "pic", zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        List list = (List) obj3;
        if (list != null) {
            Function2 function2 = (Function2) aLambdaS1026S0100000_42.l0;
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : list) {
                if (obj2 == null || !((Boolean) function2.invoke(obj4, obj2)).booleanValue()) {
                    arrayList.add(obj4);
                }
            }
            return arrayList;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue2) {
            if (zBooleanValue) {
                ((TagDetailActivity) aLambdaS1026S0100000_42.l0).c.showLoadMoreLoading();
            } else {
                ((TagDetailActivity) aLambdaS1026S0100000_42.l0).c.resetLoadMoreState();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C20631515hW c20631515hW = (C20631515hW) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (c20631515hW != null && c20631515hW.LJ() != null && zBooleanValue) {
            TextView textView = ((TageDetailHeaderFragment) aLambdaS1026S0100000_42.l0).k;
            if (textView != null) {
                textView.setVisibility(0);
            }
            RelativeLayout relativeLayout = ((TageDetailHeaderFragment) aLambdaS1026S0100000_42.l0).j;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        long curPos;
        int size;
        String storyId;
        C345401Fp newK = (C345401Fp) obj;
        LifeOneUserModel lifeOneUserModel = (LifeOneUserModel) obj2;
        UserStory userStory = (UserStory) obj3;
        Intrinsics.checkNotNullParameter(newK, "newK");
        if (lifeOneUserModel != null) {
            if (userStory != null) {
                UserStory userStory2 = lifeOneUserModel.getUserStory();
                Intrinsics.checkNotNullExpressionValue(userStory2, "getUserStory(...)");
                LogPbBean logPbBean = lifeOneUserModel.getLogPbBean();
                userStory2.setLogPb(logPbBean);
                for (AwemeWithComment awemeWithComment : userStory2.getAwemeList()) {
                    if (awemeWithComment != null) {
                        awemeWithComment.setLogPb(logPbBean);
                    }
                }
                newK.getClass();
                if (userStory2.getAwemeList() != null && !userStory2.getAwemeList().isEmpty()) {
                    int curPos2 = (int) userStory.getCurPos();
                    List<AwemeWithComment> awemeList = userStory.getAwemeList();
                    if (awemeList != null) {
                        size = awemeList.size();
                    } else {
                        size = 0;
                    }
                    if (curPos2 > size) {
                        curPos2 = size;
                    }
                    int iMax = Math.max(0, curPos2);
                    int i = curPos2 - 1;
                    if (iMax <= i) {
                        int i2 = iMax;
                        while (true) {
                            for (AwemeWithComment awemeWithComment2 : userStory2.getAwemeList()) {
                                AwemeWithComment awemeWithComment3 = userStory.getAwemeList().get(i2);
                                String storyId2 = null;
                                if (awemeWithComment3 != null) {
                                    storyId = awemeWithComment3.getStoryId();
                                } else {
                                    storyId = null;
                                }
                                if (awemeWithComment2 != null) {
                                    storyId2 = awemeWithComment2.getStoryId();
                                }
                                if (TextUtils.equals(storyId, storyId2)) {
                                    awemeWithComment2.setRead(userStory.getAwemeList().get(i2).isRead());
                                    userStory.getAwemeList().set(i2, awemeWithComment2);
                                }
                            }
                            if (i2 == i) {
                                break;
                            }
                            i2++;
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(userStory.getAwemeList());
                    userStory.setAwemeList(arrayList);
                    curPos = iMax;
                } else {
                    curPos = userStory.getCurPos();
                }
                userStory.setCurPos(curPos);
                userStory.setHasMore(userStory2.getHasMore());
                userStory.setMaxCursor(userStory2.getMaxCursor());
                userStory.setMinCursor(userStory2.getMinCursor());
                return userStory;
            }
            UserStoryRepository userStoryRepository = (UserStoryRepository) aLambdaS1026S0100000_42.l0;
            UserStory userStory3 = lifeOneUserModel.getUserStory();
            userStoryRepository.getClass();
            C20529815Ev.LIZ(userStory3);
            return userStory3;
        }
        return userStory;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1026S0100000_42 aLambdaS1026S0100000_42, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (!zBooleanValue || iIntValue == 0) {
            ((TagDetailActivity) aLambdaS1026S0100000_42.l0).c.showLoadMoreLoading();
        } else if (iIntValue > 0) {
            TagDetailActivity tagDetailActivity = (TagDetailActivity) aLambdaS1026S0100000_42.l0;
            tagDetailActivity.c.v = tagDetailActivity.X3().b;
            TagDetailActivity tagDetailActivity2 = (TagDetailActivity) aLambdaS1026S0100000_42.l0;
            int i = tagDetailActivity2.g;
            if (i == 0) {
                TagDetailPerformanceMonitorKt.LIZ().LIZ("render_duration_related_video");
                ((TagDetailActivity) aLambdaS1026S0100000_42.l0).c.notifyDataSetChanged();
                final TagDetailActivity tagDetailActivity3 = (TagDetailActivity) aLambdaS1026S0100000_42.l0;
                tagDetailActivity3.e = true;
                tagDetailActivity3.getClass();
                final Ref.IntRef intRef = new Ref.IntRef();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                final Ref.IntRef intRef2 = new Ref.IntRef();
                final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                final Ref.IntRef intRef3 = new Ref.IntRef();
                final Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                ((RecyclerView) tagDetailActivity3._$_findCachedViewById(R.id.recycler_view)).addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.15hb
                    public boolean a;
                    public boolean b;
                    public boolean c;
                    public boolean d = true;
                    public int e;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v104, types: [T, android.view.View] */
                    /* JADX WARN: Type inference failed for: r0v88, types: [T, android.view.View] */
                    /* JADX WARN: Type inference failed for: r0v96, types: [T, android.view.View] */
                    /* JADX WARN: Type inference failed for: r1v30 */
                    /* JADX WARN: Type inference failed for: r1v31, types: [T, android.view.View] */
                    /* JADX WARN: Type inference failed for: r1v39 */
                    /* JADX WARN: Type inference failed for: r1v40, types: [T, android.view.View] */
                    /* JADX WARN: Type inference failed for: r1v60 */
                    /* JADX WARN: Type inference failed for: r1v61 */
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                        TagDetailCollectionButton tagDetailCollectionButton;
                        Ref.ObjectRef<View> objectRef7;
                        View view;
                        C20632915hk c20632915hk;
                        View view2;
                        Object parent;
                        int height;
                        ViewParent parent2;
                        Object parent3;
                        ?? r1;
                        ViewGroup.LayoutParams layoutParams;
                        int i4;
                        int height2;
                        Object parent4;
                        ?? r12;
                        ViewGroup.LayoutParams layoutParams2;
                        int i5;
                        int height3;
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        ViewGroup.MarginLayoutParams marginLayoutParams2;
                        View view3;
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        this.e += i3;
                        Ref.IntRef intRef4 = intRef;
                        Integer numValueOf = null;
                        if (intRef4.element == 0) {
                            Ref.IntRef intRef5 = intRef2;
                            if (intRef5.element == 0) {
                                Ref.IntRef intRef6 = intRef3;
                                if (intRef6.element == 0) {
                                    TagDetailActivity tagDetailActivity4 = tagDetailActivity3;
                                    if (tagDetailActivity4.e && (c20632915hk = tagDetailActivity4.c.y) != null && (view2 = c20632915hk.itemView) != null) {
                                        Ref.ObjectRef<View> objectRef8 = objectRef;
                                        Ref.ObjectRef<ViewGroup> objectRef9 = objectRef2;
                                        Ref.ObjectRef<TagDetailCollectionButton> objectRef10 = objectRef3;
                                        Ref.ObjectRef<ViewGroup> objectRef11 = objectRef4;
                                        Ref.ObjectRef<View> objectRef12 = objectRef5;
                                        Ref.ObjectRef<ViewGroup> objectRef13 = objectRef6;
                                        intRef4.element = view2.getHeight();
                                        ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qh5);
                                        objectRef8.element = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                        int i6 = intRef4.element;
                                        if (Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != 0) {
                                            parent = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
                                        } else {
                                            parent = null;
                                        }
                                        if ((parent instanceof View) && (view3 = (View) parent) != null) {
                                            height = view3.getHeight();
                                        } else {
                                            height = 0;
                                        }
                                        intRef4.element = i6 - height;
                                        View view4 = objectRef8.element;
                                        if (view4 != null) {
                                            parent2 = view4.getParent();
                                        } else {
                                            parent2 = null;
                                        }
                                        boolean z = parent2 instanceof ViewGroup;
                                        T t2 = parent2;
                                        if (!z) {
                                            t2 = 0;
                                        }
                                        objectRef9.element = t2;
                                        ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zx1);
                                        objectRef10.element = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                        if (Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != 0) {
                                            parent3 = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getParent();
                                        } else {
                                            parent3 = null;
                                        }
                                        if (parent3 instanceof ViewGroup) {
                                            r1 = (View) parent3;
                                        } else {
                                            r1 = 0;
                                        }
                                        objectRef11.element = r1;
                                        if (r1 != 0) {
                                            layoutParams = r1.getLayoutParams();
                                        } else {
                                            layoutParams = null;
                                        }
                                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                            i4 = marginLayoutParams2.topMargin;
                                        } else {
                                            i4 = 0;
                                        }
                                        intRef5.element = i4;
                                        ViewGroup viewGroup = objectRef11.element;
                                        if (viewGroup != null) {
                                            height2 = viewGroup.getHeight();
                                        } else {
                                            height2 = 0;
                                        }
                                        intRef5.element = i4 + height2;
                                        ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qh_);
                                        objectRef12.element = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                        if (Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != 0) {
                                            parent4 = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getParent();
                                        } else {
                                            parent4 = null;
                                        }
                                        if (parent4 instanceof ViewGroup) {
                                            r12 = (View) parent4;
                                        } else {
                                            r12 = 0;
                                        }
                                        objectRef13.element = r12;
                                        if (r12 != 0) {
                                            layoutParams2 = r12.getLayoutParams();
                                        } else {
                                            layoutParams2 = null;
                                        }
                                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                            i5 = marginLayoutParams.topMargin;
                                        } else {
                                            i5 = 0;
                                        }
                                        intRef6.element = i5;
                                        View view5 = objectRef12.element;
                                        if (view5 != null) {
                                            height3 = view5.getHeight();
                                        } else {
                                            height3 = 0;
                                        }
                                        intRef6.element = i5 + height3;
                                    }
                                }
                            }
                        }
                        int i7 = intRef.element;
                        if (i7 > 0 && (view = (objectRef7 = objectRef).element) != null) {
                            if (this.e > i7) {
                                if (!this.a) {
                                    ViewGroup viewGroup2 = objectRef2.element;
                                    if (viewGroup2 != null) {
                                        TagDetailActivity tagDetailActivity5 = tagDetailActivity3;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
                                        ((ViewGroup) tagDetailActivity5._$_findCachedViewById(R.id.y55)).addView(objectRef7.element);
                                        tagDetailActivity5._$_findCachedViewById(R.id.y55).setVisibility(0);
                                    }
                                    this.a = true;
                                }
                            } else if (this.a) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) tagDetailActivity3._$_findCachedViewById(R.id.y55), objectRef.element);
                                ViewGroup viewGroup3 = objectRef2.element;
                                if (viewGroup3 != null) {
                                    viewGroup3.addView(objectRef.element);
                                }
                                this.a = false;
                                tagDetailActivity3._$_findCachedViewById(R.id.y55).setVisibility(8);
                            }
                        }
                        int i8 = intRef3.element;
                        if (i8 > 0 && objectRef5.element != null) {
                            if (this.e > i8) {
                                if (!this.b) {
                                    tagDetailActivity3._$_findCachedViewById(R.id.vz6).setVisibility(0);
                                    this.b = true;
                                }
                            } else if (this.b) {
                                tagDetailActivity3._$_findCachedViewById(R.id.vz6).setVisibility(8);
                                this.b = false;
                            }
                        }
                        if (intRef2.element > 0 && (tagDetailCollectionButton = objectRef3.element) != null && tagDetailCollectionButton.getVisibility() == 0) {
                            if (this.e > intRef2.element) {
                                if (!this.c) {
                                    ViewGroup viewGroup4 = objectRef4.element;
                                    if (viewGroup4 != null) {
                                        Ref.ObjectRef<TagDetailCollectionButton> objectRef14 = objectRef3;
                                        final TagDetailActivity tagDetailActivity6 = tagDetailActivity3;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, objectRef14.element);
                                        ((ViewGroup) tagDetailActivity6._$_findCachedViewById(R.id.zxy)).addView(objectRef14.element, new FrameLayout.LayoutParams(-1, -1));
                                        TimonTransmit.android_view_View_post(tagDetailActivity6._$_findCachedViewById(R.id.zxz), new Runnable() { // from class: X.15hm
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                if (((TextView) tagDetailActivity6._$_findCachedViewById(R.id.zxz)).getLineCount() > 1) {
                                                    ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(C047S.LIZ(0), -2);
                                                    layoutParams3.topToTop = R.id.zxy;
                                                    layoutParams3.leftToLeft = R.id.y5z;
                                                    layoutParams3.rightToLeft = R.id.zxy;
                                                    ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = C047S.LIZ(12);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tagDetailActivity6._$_findCachedViewById(R.id.zxz), layoutParams3);
                                                }
                                            }
                                        });
                                        tagDetailActivity6._$_findCachedViewById(R.id.y5z).setVisibility(0);
                                    }
                                    TagDetailCollectionButton tagDetailCollectionButton2 = objectRef3.element;
                                    if (tagDetailCollectionButton2 != null) {
                                        tagDetailCollectionButton2.setPosition(1);
                                    }
                                    this.c = true;
                                    if (this.d) {
                                        TagDetailVM tagDetailVMX3 = tagDetailActivity3.X3();
                                        TagDetailCollectionButton tagDetailCollectionButton3 = objectRef3.element;
                                        if (tagDetailCollectionButton3 != null) {
                                            numValueOf = Integer.valueOf(tagDetailCollectionButton3.getPosition());
                                        }
                                        C20630015hH.LIZ(tagDetailVMX3, numValueOf);
                                        this.d = false;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (!this.c) {
                                return;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) tagDetailActivity3._$_findCachedViewById(R.id.zxy), objectRef3.element);
                            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(C047S.LIZ(92), C047S.LIZ(36));
                            layoutParams3.rightToRight = R.id.qh__res_0x7f0a6da6;
                            layoutParams3.bottomToBottom = R.id.qh__res_0x7f0a6da6;
                            ViewGroup viewGroup5 = objectRef4.element;
                            if (viewGroup5 != null) {
                                viewGroup5.addView(objectRef3.element, layoutParams3);
                            }
                            TagDetailCollectionButton tagDetailCollectionButton4 = objectRef3.element;
                            if (tagDetailCollectionButton4 != null) {
                                tagDetailCollectionButton4.setPosition(0);
                            }
                            this.c = false;
                            tagDetailActivity3._$_findCachedViewById(R.id.y5z).setVisibility(8);
                        }
                    }
                });
            } else {
                C20632815hj c20632815hj = tagDetailActivity2.c;
                c20632815hj.notifyItemRangeInserted(i, c20632815hj.getBasicItemCount() - ((TagDetailActivity) aLambdaS1026S0100000_42.l0).g);
                C20632815hj c20632815hj2 = ((TagDetailActivity) aLambdaS1026S0100000_42.l0).c;
                c20632815hj2.notifyItemChanged(c20632815hj2.getItemCount() - 1);
            }
            TagDetailActivity tagDetailActivity4 = (TagDetailActivity) aLambdaS1026S0100000_42.l0;
            tagDetailActivity4.g = tagDetailActivity4.c.getBasicItemCount();
        }
        return Unit.INSTANCE;
    }
}
