package com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework;

import X.C1070770drU;
import X.C1070780drV;
import X.C1070790drW;
import X.C1081700e97;
import X.C1081890e9Q;
import X.C1081910e9S;
import X.C1090680eNb;
import X.C12ZW;
import X.C15NY;
import X.C1849310y7C;
import X.C1849620y7h;
import X.C20553215Nv;
import X.C20647315k4;
import X.C514040Jz5;
import X.C962650b36;
import X.C970203k1;
import X.InterfaceC1082350eAA;
import X.InterfaceC1861020yQ5;
import Y.ACListenerS16S0400000_24;
import Y.ACListenerS25S0300000_24;
import Y.ACListenerS5S0401000_24;
import Y.ACListenerS8S0301000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelForward2StoryContact;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelMoreFriendsContact;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelSocialNetworkGroupContact;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ImFeedLppPostscriptAdjustExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.flow.api.IFlowBizService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS126S0101000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LongPressPanelIMContactAdapter extends RecyclerView.Adapter<C1070770drU> {
    public final LongPressPanelParams a;
    public final C1090680eNb b;
    public List<IMContact> c;
    public final Function2<LongPressPanelIMShareView, Map<String, String>, Unit> d;
    public final Lazy e;
    public final Lazy f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public final C1081890e9Q LLLLIL() {
        List<IMContact> list = this.c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof LongPressPanelSocialNetworkGroupContact) {
                arrayList.add(obj);
            }
        }
        LongPressPanelSocialNetworkGroupContact longPressPanelSocialNetworkGroupContact = (LongPressPanelSocialNetworkGroupContact) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
        if (longPressPanelSocialNetworkGroupContact != null) {
            return longPressPanelSocialNetworkGroupContact.getGroupInfo();
        }
        return null;
    }

    public final void LLLLJI() {
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = this.b.LIZIZ.LIZLLL();
        if (longPressPanelViewModelLIZLLL != null) {
            List<IMContact> list = this.c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if ((obj instanceof IMUser) || (obj instanceof IMConversation)) {
                    arrayList.add(obj);
                }
            }
            longPressPanelViewModelLIZLLL.o = arrayList;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.c.get(i).getUserSource() == IMContact.UserSource.Flow) {
            return 4;
        }
        IMContact iMContact = this.c.get(i);
        if (iMContact instanceof LongPressPanelForward2StoryContact) {
            return 0;
        }
        if (iMContact instanceof LongPressPanelMoreFriendsContact) {
            return 2;
        }
        if (iMContact instanceof LongPressPanelSocialNetworkGroupContact) {
            return 5;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        LongPressPanelIMShareView longPressPanelIMShareView;
        String aid;
        LongPressPanelSocialNetworkGroupContact longPressPanelSocialNetworkGroupContact;
        LongPressPanelViewModel longPressPanelViewModelLIZLLL;
        LinkedHashSet<IMContact> linkedHashSet;
        LinkedHashSet<IMContact> linkedHashSet2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        View view = holder.itemView;
        C1081890e9Q groupInfo = null;
        IMContact iMContact = null;
        groupInfo = null;
        groupInfo = null;
        if ((view instanceof LongPressPanelIMShareView) && (longPressPanelIMShareView = (LongPressPanelIMShareView) view) != null) {
            if (longPressPanelIMShareView.getViewType() == 1) {
                if (holder.getAdapterPosition() < this.c.size()) {
                    iMContact = this.c.get(holder.getAdapterPosition());
                }
                LongPressPanelViewModel longPressPanelViewModelLIZLLL2 = this.b.LIZIZ.LIZLLL();
                if (longPressPanelViewModelLIZLLL2 == null || (linkedHashSet2 = longPressPanelViewModelLIZLLL2.f9895m) == null || !CollectionsKt___CollectionsKt.contains(linkedHashSet2, iMContact)) {
                    IExternalContactService contactService = IMProxy.get().getContactService();
                    int adapterPosition = holder.getAdapterPosition();
                    Aweme awemeExtractAwemeFromSharePackage = ShareUtilImpl.LJJJLIIL().extractAwemeFromSharePackage(this.a.y);
                    LongPressPanelParams longPressPanelParams = this.a;
                    contactService.LJIJJLI(adapterPosition, iMContact, awemeExtractAwemeFromSharePackage, false, longPressPanelParams.b, longPressPanelParams.LIZJ(), null);
                }
                if (iMContact != null && (longPressPanelViewModelLIZLLL = this.b.LIZIZ.LIZLLL()) != null && (linkedHashSet = longPressPanelViewModelLIZLLL.f9895m) != null && !linkedHashSet.contains(iMContact)) {
                    linkedHashSet.add(iMContact);
                    return;
                }
                return;
            }
            if (longPressPanelIMShareView.getViewType() != 5) {
                return;
            }
            Object tag = longPressPanelIMShareView.getTag(R.id.zzw);
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(tag, bool)) {
                return;
            }
            longPressPanelIMShareView.setTag(R.id.zzw, bool);
            if (holder.getAdapterPosition() < this.c.size()) {
                IMContact iMContact2 = this.c.get(holder.getAdapterPosition());
                if ((iMContact2 instanceof LongPressPanelSocialNetworkGroupContact) && (longPressPanelSocialNetworkGroupContact = (LongPressPanelSocialNetworkGroupContact) iMContact2) != null) {
                    groupInfo = longPressPanelSocialNetworkGroupContact.getGroupInfo();
                }
            }
            IMProxy.get().getShareService().LJLZ();
            C1849620y7h c1849620y7h = C1849620y7h.LIZ;
            LongPressPanelParams longPressPanelParams2 = this.a;
            String str = longPressPanelParams2.b;
            Aweme aweme = longPressPanelParams2.getAweme();
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            c1849620y7h.LJFF(groupInfo, str, "long_press", aid);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0175  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup r14, int r15) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMContactAdapter.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        LongPressPanelIMShareView longPressPanelIMShareView;
        LongPressPanelIMShareView longPressPanelIMShareView2;
        int i2;
        Object parent;
        View view;
        Object parent2;
        SocialIMViewModel socialIMViewModelLJ;
        MutableLiveData<Boolean> mutableLiveData;
        View view2;
        String str;
        Object parent3;
        View view3;
        LinkedHashSet<IMContact> linkedHashSet;
        int iLIZIZ;
        LongPressPanelSmartCircleImageView avatarView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LongPressPanelSmartCircleImageView avatarView2;
        LongPressPanelIMShareView longPressPanelIMShareView3;
        IMContact iMContact;
        int i3;
        LinkedHashSet<IMContact> linkedHashSet2;
        Drawable defaultAvatar;
        C1070770drU holder = (C1070770drU) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view4 = holder.itemView;
        if ((view4 instanceof LongPressPanelIMShareView) && (longPressPanelIMShareView = (LongPressPanelIMShareView) view4) != null) {
            int viewType = longPressPanelIMShareView.getViewType();
            int i4 = i;
            if (viewType != 0) {
                if (viewType != 1) {
                    if (viewType != 2) {
                        if (viewType != 4) {
                            if (viewType == 5) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressPanelIMShareView, new ACListenerS16S0400000_24(longPressPanelIMShareView, this, LLLLIL(), longPressPanelIMShareView, 4));
                            }
                        } else {
                            C1070780drV c1070780drV = (C1070780drV) this.f.getValue();
                            c1070780drV.getClass();
                            View view5 = holder.itemView;
                            if ((view5 instanceof LongPressPanelIMShareView) && (longPressPanelIMShareView3 = (LongPressPanelIMShareView) view5) != null && (iMContact = (IMContact) CollectionsKt___CollectionsKt.getOrNull(c1070780drV.LIZJ, i4)) != null) {
                                LongPressPanelSmartCircleImageView avatarView3 = longPressPanelIMShareView3.getAvatarView();
                                if (avatarView3 != null) {
                                    CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                                    LongPressPanelIMShareView.x.getClass();
                                    builderNewBuilder.cornersRadius(C1081700e97.LIZIZ() / 2.0f);
                                    avatarView3.setCircleOptions(builderNewBuilder.build());
                                    IFlowBizService iFlowBizService = IFlowBizService.Companion.get();
                                    if (iFlowBizService != null && (defaultAvatar = iFlowBizService.getDefaultAvatar()) != null) {
                                        GenericDraweeHierarchy hierarchy = avatarView3.getHierarchy();
                                        if (hierarchy == null) {
                                            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(avatarView3.getContext().getResources());
                                            genericDraweeHierarchyBuilder.setPlaceholderImage(defaultAvatar);
                                            genericDraweeHierarchyBuilder.setFailureImage(defaultAvatar);
                                            hierarchy = genericDraweeHierarchyBuilder.build();
                                        } else {
                                            hierarchy.setPlaceholderImage(defaultAvatar);
                                            hierarchy.setFailureImage(defaultAvatar);
                                        }
                                        avatarView3.setHierarchy(hierarchy);
                                    }
                                    FrescoHelper.LIZJ(avatarView3, iMContact.getDisplayAvatar());
                                }
                                longPressPanelIMShareView3.E1(iMContact.getDisplayName());
                                LongPressPanelViewModel longPressPanelViewModelLIZLLL = c1070780drV.LIZIZ.LIZIZ.LIZLLL();
                                if (longPressPanelViewModelLIZLLL != null && (linkedHashSet2 = longPressPanelViewModelLIZLLL.k) != null && linkedHashSet2.contains(iMContact)) {
                                    i3 = 3;
                                } else {
                                    i3 = 0;
                                }
                                C1070780drV.LIZ(i3, longPressPanelIMShareView3);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressPanelIMShareView3, new ACListenerS5S0401000_24(longPressPanelIMShareView3, c1070780drV, longPressPanelIMShareView3, iMContact, i4, 0));
                            }
                        }
                    } else {
                        this.a.y.getExtras().putBoolean("enable_new_panel_ui", true);
                        C1081700e97 c1081700e97 = LongPressPanelIMShareView.x;
                        C1090680eNb c1090680eNb = this.b;
                        c1081700e97.getClass();
                        C1081700e97.LJFF(longPressPanelIMShareView, c1090680eNb);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressPanelIMShareView, new ACListenerS25S0300000_24(longPressPanelIMShareView, this, longPressPanelIMShareView, 15));
                    }
                } else {
                    LongPressPanelUserIMShareViewManager longPressPanelUserIMShareViewManager = (LongPressPanelUserIMShareViewManager) this.e.getValue();
                    longPressPanelUserIMShareViewManager.getClass();
                    View view6 = holder.itemView;
                    if ((view6 instanceof LongPressPanelIMShareView) && (longPressPanelIMShareView2 = (LongPressPanelIMShareView) view6) != null) {
                        IMContact iMContact2 = longPressPanelUserIMShareViewManager.LIZJ.get(i4);
                        longPressPanelIMShareView2.setContact(iMContact2);
                        LongPressPanelSmartCircleImageView avatarView4 = longPressPanelIMShareView2.getAvatarView();
                        if (avatarView4 != null) {
                            boolean z = iMContact2 instanceof IMConversation;
                            if (z) {
                                CircleOptions.Builder builderNewBuilder2 = CircleOptions.newBuilder();
                                builderNewBuilder2.cornersRadius(0.0f);
                                avatarView4.setCircleOptions(builderNewBuilder2.build());
                            } else {
                                avatarView4.a = new ALambdaS953S0100000_16(avatarView4, 15);
                                if (avatarView4.getMeasuredWidth() != 0) {
                                    iLIZIZ = avatarView4.getMeasuredWidth();
                                } else {
                                    LongPressPanelIMShareView.x.getClass();
                                    iLIZIZ = C1081700e97.LIZIZ();
                                }
                                float f = iLIZIZ / 2.0f;
                                CircleOptions.Builder builderNewBuilder3 = CircleOptions.newBuilder();
                                builderNewBuilder3.cornersRadius(f);
                                avatarView4.setCircleOptions(builderNewBuilder3.build());
                            }
                            if (iMContact2 instanceof IMUser) {
                                Context context = avatarView4.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                Drawable drawableLIZJ = C12ZW.LIZJ(context, R.drawable.__res_0x7f082897);
                                if (drawableLIZJ != null && (avatarView2 = longPressPanelIMShareView2.getAvatarView()) != null) {
                                    avatarView2.setImageDrawable(drawableLIZJ);
                                }
                                IMUser iMUser = (IMUser) iMContact2;
                                UrlModel avatarSmall = iMUser.getAvatarSmall();
                                if (avatarSmall == null) {
                                    avatarSmall = iMUser.getDisplayAvatar();
                                }
                                LongPressPanelUserIMShareViewManager.LIZ(avatarView4, avatarSmall);
                            } else if (z) {
                                Context context2 = avatarView4.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                Drawable drawableLIZJ2 = C12ZW.LIZJ(context2, R.drawable.__res_0x7f08149c);
                                if (drawableLIZJ2 != null && (avatarView = longPressPanelIMShareView2.getAvatarView()) != null) {
                                    avatarView.setImageDrawable(drawableLIZJ2);
                                }
                                LongPressPanelUserIMShareViewManager.LIZ(avatarView4, iMContact2.getDisplayAvatar());
                            } else {
                                LongPressPanelUserIMShareViewManager.LIZ(avatarView4, iMContact2.getDisplayAvatar());
                            }
                            String strLIZ = C1070790drW.LIZ(iMContact2);
                            TextView activeView = longPressPanelIMShareView2.getActiveView();
                            if (activeView != null) {
                                activeView.setVisibility(0);
                            }
                            if (strLIZ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(longPressPanelIMShareView2, R.id.y_m)) != null) {
                                if (longPressPanelIMShareView2.getStreak() == null) {
                                    longPressPanelIMShareView2.setStreak(C20553215Nv.LIZIZ.LJIILLIIL());
                                }
                                StreakUIConfigParams.Companion.getClass();
                                C1849310y7C c1849310y7C = new C1849310y7C();
                                c1849310y7C.LIZ.setIconWidth(11);
                                c1849310y7C.LIZ.setIconHeight(14);
                                c1849310y7C.LIZ.setIcon2TextMargin(2);
                                c1849310y7C.LIZ.setTextSizeDp(10);
                                c1849310y7C.LIZ.setAdaptLargeFontMode(longPressPanelIMShareView2.getAdaptLargeFontMode());
                                c1849310y7C.LIZ.setGrayTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getResources(), R.color.__res_0x7f0610f3));
                                c1849310y7C.LIZ.setRecoverTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getResources(), R.color.__res_0x7f0610f3));
                                c1849310y7C.LIZ.setOnlyWhiteBg(true);
                                C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, strLIZ, "more_long_press", false, c1849310y7C.LIZ, (WeakReference<InterfaceC1082350eAA>) new WeakReference(longPressPanelIMShareView2.getStreakCallback()));
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) {
                                    InterfaceC1861020yQ5 streak = longPressPanelIMShareView2.getStreak();
                                    if (streak != null) {
                                        streak.setViewVisibility(0);
                                    }
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                                    InterfaceC1861020yQ5 streak2 = longPressPanelIMShareView2.getStreak();
                                    if (streak2 != null) {
                                        streak2.LIZ(c15ny);
                                    }
                                }
                            }
                        }
                        if (iMContact2 instanceof IMConversation) {
                            TextView titleView = longPressPanelIMShareView2.getTitleView();
                            if (titleView != null) {
                                IMProxy.get().getShareService().LJJJJZI((IMConversation) iMContact2, titleView, true, Boolean.FALSE);
                            }
                        } else {
                            longPressPanelIMShareView2.E1(iMContact2.getDisplayName());
                        }
                        LongPressPanelViewModel longPressPanelViewModelLIZLLL2 = longPressPanelUserIMShareViewManager.LIZIZ.LIZIZ.LIZLLL();
                        if (longPressPanelViewModelLIZLLL2 != null && (linkedHashSet = longPressPanelViewModelLIZLLL2.k) != null && linkedHashSet.contains(iMContact2)) {
                            i2 = 3;
                        } else {
                            i2 = 0;
                        }
                        longPressPanelUserIMShareViewManager.LJFF(i2, longPressPanelIMShareView2, iMContact2);
                        if (C962650b36.LIZIZ()) {
                            longPressPanelIMShareView2.r.LIZIZ = false;
                            LppAdaptLargeFontModeExp.LIZ.getClass();
                            if (LppAdaptLargeFontModeExp.LIZLLL()) {
                                DuxImageView multiShareSelected = longPressPanelIMShareView2.getMultiShareSelected();
                                if (multiShareSelected != null) {
                                    C20647315k4.LIZLLL(multiShareSelected, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                                DuxImageView multiShareSelected2 = longPressPanelIMShareView2.getMultiShareSelected();
                                if (multiShareSelected2 != null) {
                                    parent3 = multiShareSelected2.getParent();
                                } else {
                                    parent3 = null;
                                }
                                if ((parent3 instanceof ViewGroup) && (view3 = (View) parent3) != null) {
                                    C20647315k4.LIZLLL(view3, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                            } else {
                                DuxImageView multiShareSelected3 = longPressPanelIMShareView2.getMultiShareSelected();
                                if (multiShareSelected3 != null) {
                                    C20647315k4.LIZLLL(multiShareSelected3, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                                DuxImageView multiShareSelected4 = longPressPanelIMShareView2.getMultiShareSelected();
                                if (multiShareSelected4 != null) {
                                    parent = multiShareSelected4.getParent();
                                } else {
                                    parent = null;
                                }
                                if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                                    C20647315k4.LIZLLL(view, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                            }
                            DuxImageView multiShareSelected5 = longPressPanelIMShareView2.getMultiShareSelected();
                            if (multiShareSelected5 != null) {
                                parent2 = null;
                                multiShareSelected5.setImageDrawable(DrawableDslKt.tintDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(longPressPanelIMShareView2.getContext().getResources(), R.color.white), ResourcesCompat.getDrawable(longPressPanelIMShareView2.getContext().getResources(), R.drawable.__res_0x7f082b9a, null)));
                            } else {
                                parent2 = null;
                            }
                            DuxImageView multiShareSelected6 = longPressPanelIMShareView2.getMultiShareSelected();
                            if (multiShareSelected6 != null) {
                                parent2 = multiShareSelected6.getParent();
                            }
                            if ((parent2 instanceof ViewGroup) && (view2 = (View) parent2) != null) {
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
                                gradientDrawable.setShape(1);
                                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                if (ImFeedLppPostscriptAdjustExp.LIZ()) {
                                    str = "#FFFFFF";
                                } else {
                                    str = "#F3F3F4";
                                }
                                gradientDrawable.setStroke(iRoundToInt, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                                view2.setBackground(gradientDrawable);
                            }
                            longPressPanelUserIMShareViewManager.LJI(longPressPanelIMShareView2, iMContact2);
                            i4 = i4;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressPanelIMShareView2, new ACListenerS8S0301000_24(i4, longPressPanelIMShareView2, longPressPanelUserIMShareViewManager, iMContact2, 0));
                            if (ImFeedLppPostscriptAdjustExp.LIZ() && (socialIMViewModelLJ = longPressPanelUserIMShareViewManager.LIZIZ.LIZIZ.LJ()) != null && (mutableLiveData = socialIMViewModelLJ.a) != null) {
                                mutableLiveData.observe(longPressPanelUserIMShareViewManager.LIZIZ.LIZIZ.LIZJ(), new C514040Jz5(new ALambdaS908S0100000_24(holder, 463)));
                            }
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressPanelIMShareView2, new ACListenerS8S0301000_24(i4, longPressPanelIMShareView2, longPressPanelUserIMShareViewManager, iMContact2, 1));
                        }
                        longPressPanelUserIMShareViewManager.LIZIZ(longPressPanelIMShareView2, longPressPanelUserIMShareViewManager.LIZJ.get(i4));
                    }
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressPanelIMShareView, new ACListenerS25S0300000_24(longPressPanelIMShareView, this, longPressPanelIMShareView, 14));
            }
            LongPressPanelSmartCircleImageView avatarView5 = longPressPanelIMShareView.getAvatarView();
            if (avatarView5 != null) {
                IMProxy.get().getShareService().LJIIL().LIZ(2, new C1081910e9S(this.c.get(i4), new C970203k1(longPressPanelIMShareView, CollectionsKt__CollectionsKt.listOf((Object[]) new SmartCircleImageView[]{avatarView5, longPressPanelIMShareView.getAvatarBGView()})), null, "LongPressPanelIMContactAdapter", 4), new ALambdaS549S0200000_24(longPressPanelIMShareView, this, 69), new ALambdaS126S0101000_24(i4, this, 14), new ALambdaS961S0100000_24(this, 50));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LongPressPanelIMContactAdapter(LongPressPanelParams params, C1090680eNb pUIManager, List<IMContact> data, Function2<? super LongPressPanelIMShareView, ? super Map<String, String>, Unit> function2) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = params;
        this.b = pUIManager;
        this.c = data;
        this.d = function2;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 506));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 505));
        LLLLJI();
    }
}
