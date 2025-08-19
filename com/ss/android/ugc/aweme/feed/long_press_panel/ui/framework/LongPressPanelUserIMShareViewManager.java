package com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework;

import X.C1090680eNb;
import X.C1846190y2A;
import X.C1855070yGU;
import X.C962650b36;
import X.InterfaceC1854770yG0;
import X.InterfaceC1861020yQ5;
import X.InterfaceC781030Ude;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.ui.shareim.bean.VideoShareToDailyIMContact;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMResourceOpt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelUserIMShareViewManager {
    public static final /* synthetic */ int LJII = 0;
    public final LongPressPanelParams LIZ;
    public final C1090680eNb LIZIZ;
    public final List<IMContact> LIZJ;
    public final Function2<LongPressPanelIMShareView, Map<String, String>, Unit> LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public final boolean LIZJ(IMContact iMContact) {
        MutableLiveData<List<IMContact>> mutableLiveData;
        List<IMContact> value;
        SocialIMViewModel socialIMViewModelLJ = this.LIZIZ.LIZIZ.LJ();
        if (socialIMViewModelLJ == null || (mutableLiveData = socialIMViewModelLJ.e) == null || (value = mutableLiveData.getValue()) == null || !value.contains(iMContact)) {
            return false;
        }
        return true;
    }

    public static void LJ(IMContact iMContact, String str) {
        IMProxy.get().getShareService().LJJJJLL(iMContact, "LongPressPanelUserIMShareViewManager", "show status text", str);
    }

    public static void LIZ(LongPressPanelSmartCircleImageView longPressPanelSmartCircleImageView, UrlModel urlModel) {
        if (ABIMResourceOpt.LIZ()) {
            IMProxy.get().getMiscService().bindImage(longPressPanelSmartCircleImageView, urlModel, "LongPressPanel");
            longPressPanelSmartCircleImageView.getHierarchy().setFailureImage((Drawable) null);
        } else {
            FrescoHelper.LIZJ(longPressPanelSmartCircleImageView, urlModel);
        }
        IMProxy.get().getShareService().LJJJLL(longPressPanelSmartCircleImageView, Boolean.TRUE, Boolean.FALSE);
    }

    public final void LIZIZ(final LongPressPanelIMShareView longPressPanelIMShareView, final IMContact iMContact) {
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLIZIZ;
        IImUserActiveService userActiveStatusService = IMProxy.get().getUserActiveStatusService();
        if (userActiveStatusService != null) {
            activeStatusViewHolderHolderLIZIZ = userActiveStatusService.LIZIZ(new ImageView(longPressPanelIMShareView.getContext()), UserActiveFetchScene.LONG_PRESS_PULL, this.LIZIZ.LIZIZ.LIZJ());
        } else {
            activeStatusViewHolderHolderLIZIZ = null;
        }
        InterfaceC781030Ude interfaceC781030Ude = new InterfaceC781030Ude() { // from class: com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelUserIMShareViewManager$fetchUserActiveStatus$onActiveStatusUpdateCallback$1
            public SpannableStringBuilder LIZ;

            @Override // X.InterfaceC781030Ude
            public final void LIZ(Pair<Boolean, String> pair) {
                Object parent;
                View view;
                LongPressPanelUserIMShareViewManager longPressPanelUserIMShareViewManager = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("activeStatus=");
                sb.append(pair);
                String strRelease = StringBuilderCache.release(sb);
                IMContact iMContact2 = iMContact;
                longPressPanelUserIMShareViewManager.getClass();
                LongPressPanelUserIMShareViewManager.LJ(iMContact2, strRelease);
                boolean z = false;
                if (pair.getFirst().booleanValue()) {
                    longPressPanelIMShareView.setActiveStatus(1);
                    Set<String> set = this.LIZIZ.LIZIZ.LIZJ.D;
                    String secUid = iMContact.getSecUid();
                    if (secUid == null) {
                        secUid = iMContact.toString();
                    }
                    set.add(secUid);
                    LongPressPanelUserIMShareViewManager longPressPanelUserIMShareViewManager2 = this.LIZIZ;
                    LongPressPanelIMShareView longPressPanelIMShareView2 = longPressPanelIMShareView;
                    longPressPanelUserIMShareViewManager2.getClass();
                    if (!IMExtKt.LJIIIIZZ(longPressPanelIMShareView2.getMultiShareSelected()) && longPressPanelIMShareView2.getShareState() == 0) {
                        ImageView userActiveStatusView = longPressPanelIMShareView2.getUserActiveStatusView();
                        if (userActiveStatusView != null) {
                            parent = userActiveStatusView.getParent();
                        } else {
                            parent = null;
                        }
                        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                            view.setVisibility(0);
                        }
                        ImageView userActiveStatusView2 = longPressPanelIMShareView2.getUserActiveStatusView();
                        if (userActiveStatusView2 != null) {
                            userActiveStatusView2.setVisibility(0);
                        }
                    }
                }
                LongPressPanelUserIMShareViewManager longPressPanelUserIMShareViewManager3 = this.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("incentive feature open=");
                C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
                InterfaceC1854770yG0 interfaceC1854770yG0LIZJ = c1855070yGU.LIZJ();
                C1846190y2A c1846190y2A = C1846190y2A.LIZ;
                sb2.append(interfaceC1854770yG0LIZJ.LJIIL(c1846190y2A));
                String strRelease2 = StringBuilderCache.release(sb2);
                IMContact iMContact3 = iMContact;
                longPressPanelUserIMShareViewManager3.getClass();
                LongPressPanelUserIMShareViewManager.LJ(iMContact3, strRelease2);
                if (c1855070yGU.LIZJ().LJIIL(c1846190y2A) && (c1855070yGU.LIZJ().LJII(iMContact) || c1855070yGU.LIZJ().LJIIJ(iMContact))) {
                    this.LIZ = c1855070yGU.ui().LJFF(iMContact);
                    IMContact iMContact4 = iMContact;
                    if (iMContact4 instanceof IMUser) {
                        ((IMUser) iMContact4).setIncentiveChat(true);
                    } else if (iMContact4 instanceof IMConversation) {
                        ((IMConversation) iMContact4).setIncentiveChat(true);
                    }
                } else {
                    this.LIZ = null;
                    IMContact iMContact5 = iMContact;
                    if (iMContact5 instanceof IMUser) {
                        ((IMUser) iMContact5).setIncentiveChat(false);
                    } else if (iMContact5 instanceof IMConversation) {
                        ((IMConversation) iMContact5).setIncentiveChat(false);
                    }
                }
                String second = pair.getSecond();
                if (second == null || second.length() == 0) {
                    z = true;
                }
                if (z) {
                    LongPressPanelUserIMShareViewManager longPressPanelUserIMShareViewManager4 = this.LIZIZ;
                    IMContact iMContact6 = iMContact;
                    longPressPanelUserIMShareViewManager4.getClass();
                    LongPressPanelUserIMShareViewManager.LJ(iMContact6, "activeStatus text isNullOrEmpty");
                    TextView activeView = longPressPanelIMShareView.getActiveView();
                    if (activeView != null) {
                        activeView.setVisibility(8);
                    }
                    LIZIZ(longPressPanelIMShareView, pair);
                    return;
                }
                TextView titleView = longPressPanelIMShareView.getTitleView();
                if (titleView != null) {
                    titleView.setMaxLines(1);
                }
                LongPressPanelIMShareView longPressPanelIMShareView3 = longPressPanelIMShareView;
                ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(pair, (Pair<Boolean, String>) 210);
                longPressPanelIMShareView3.getClass();
                TextView activeView2 = longPressPanelIMShareView3.getActiveView();
                if (activeView2 != null) {
                    aLambdaS888S0100000_4.invoke(activeView2);
                }
                LIZIZ(longPressPanelIMShareView, pair);
                if (longPressPanelIMShareView.getShareState() == 3) {
                    TextView activeView3 = longPressPanelIMShareView.getActiveView();
                    if (activeView3 != null) {
                        activeView3.setVisibility(8);
                    }
                    InterfaceC1861020yQ5 streak = longPressPanelIMShareView.getStreak();
                    if (streak != null) {
                        streak.setViewVisibility(8);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:21:0x00a4  */
            /* JADX WARN: Type inference failed for: r0v31, types: [T, android.text.SpannableStringBuilder] */
            /* JADX WARN: Type inference failed for: r4v0, types: [T, android.text.SpannableStringBuilder, java.lang.CharSequence] */
            /* JADX WARN: Type inference failed for: r7v0, types: [T, android.text.SpannableStringBuilder, java.lang.CharSequence] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView r15, kotlin.Pair<java.lang.Boolean, java.lang.String> r16) {
                /*
                    Method dump skipped, instructions count: 289
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelUserIMShareViewManager$fetchUserActiveStatus$onActiveStatusUpdateCallback$1.LIZIZ(com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView, kotlin.Pair):void");
            }
        };
        if (iMContact instanceof IMUser) {
            if (activeStatusViewHolderHolderLIZIZ != null) {
                activeStatusViewHolderHolderLIZIZ.LIZIZ(iMContact.getSecUid(), 0, interfaceC781030Ude);
            }
        } else {
            if (!(iMContact instanceof IMConversation) || activeStatusViewHolderHolderLIZIZ == null) {
                return;
            }
            activeStatusViewHolderHolderLIZIZ.LIZIZ(((IMConversation) iMContact).getConversationId(), 1, interfaceC781030Ude);
        }
    }

    public final void LJI(LongPressPanelIMShareView longPressPanelIMShareView, IMContact iMContact) {
        View view;
        View view2;
        View view3;
        Object parent = null;
        if (LIZJ(iMContact)) {
            LongPressPanelSmartCircleImageView avatarView = longPressPanelIMShareView.getAvatarView();
            if (avatarView != null) {
                avatarView.setAlpha(0.5f);
            }
            ImageView airplaneView = longPressPanelIMShareView.getAirplaneView();
            if (airplaneView != null) {
                airplaneView.setVisibility(8);
            }
            ImageView userActiveStatusView = longPressPanelIMShareView.getUserActiveStatusView();
            if (userActiveStatusView != null) {
                userActiveStatusView.setVisibility(8);
            }
            ImageView userActiveStatusView2 = longPressPanelIMShareView.getUserActiveStatusView();
            if (userActiveStatusView2 != null) {
                parent = userActiveStatusView2.getParent();
            }
            if ((parent instanceof ViewGroup) && (view3 = (View) parent) != null) {
                view3.setVisibility(8);
            }
            DuxImageView multiShareSelected = longPressPanelIMShareView.getMultiShareSelected();
            if (multiShareSelected != null) {
                multiShareSelected.setClickable(false);
                multiShareSelected.setVisibility(0);
                Object parent2 = multiShareSelected.getParent();
                if ((parent2 instanceof ViewGroup) && (view2 = (View) parent2) != null) {
                    view2.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        LongPressPanelSmartCircleImageView avatarView2 = longPressPanelIMShareView.getAvatarView();
        if (avatarView2 != null) {
            avatarView2.setAlpha(1.0f);
        }
        DuxImageView multiShareSelected2 = longPressPanelIMShareView.getMultiShareSelected();
        if (multiShareSelected2 != null) {
            multiShareSelected2.setVisibility(8);
        }
        ImageView userActiveStatusView3 = longPressPanelIMShareView.getUserActiveStatusView();
        if (userActiveStatusView3 != null) {
            userActiveStatusView3.setVisibility(8);
        }
        ImageView airplaneView2 = longPressPanelIMShareView.getAirplaneView();
        if (airplaneView2 != null) {
            airplaneView2.setVisibility(8);
        }
        ImageView airplaneView3 = longPressPanelIMShareView.getAirplaneView();
        if (airplaneView3 != null) {
            parent = airplaneView3.getParent();
        }
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            view.setVisibility(8);
        }
        LIZIZ(longPressPanelIMShareView, iMContact);
    }

    public final void LIZLLL(int i, LongPressPanelIMShareView longPressPanelIMShareView, IMContact iMContact) {
        int i2;
        String str;
        if (CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZJ) instanceof VideoShareToDailyIMContact) {
            i2 = i - 1;
        } else {
            i2 = i;
        }
        if (IMProxy.get().getShareService().LLIIIZ(IMProxy.get().getContactService().LJJJJLL(iMContact))) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        String strValueOf = String.valueOf(IMProxy.get().getShareService().LJJL(iMContact));
        int i3 = i2 + 1;
        this.LIZ.y.getExtras().putInt("rank", i3);
        this.LIZ.y.getExtras().putInt("is_friend_online", longPressPanelIMShareView.getActiveStatus());
        this.LIZ.y.getExtras().putInt("share_cell_order", i3);
        this.LIZ.y.getExtras().putString("recent_share", str);
        this.LIZ.y.getExtras().putString("recent_talk", strValueOf);
        this.LIZ.y.getExtras().putString("click_position", String.valueOf(i + 1));
        this.LIZ.y.getExtras().putBoolean("isLongPressPanel", true);
        this.LIZ.y.getExtras().putString("panel_type", "long_press");
        if (C962650b36.LIZIZ()) {
            this.LIZ.y.getExtras().putString("button_name", "捎句话");
        }
    }

    public final void LJFF(int i, LongPressPanelIMShareView longPressPanelIMShareView, IMContact iMContact) {
        Object parent;
        Object parent2;
        View view;
        View view2;
        View view3;
        Object parent3;
        View view4;
        View view5;
        if (longPressPanelIMShareView != null) {
            Object parent4 = null;
            if (i != 0) {
                if (i == 3) {
                    TextView titleView = longPressPanelIMShareView.getTitleView();
                    if (titleView != null) {
                        titleView.setVisibility(8);
                    }
                    TextView activeView = longPressPanelIMShareView.getActiveView();
                    if (activeView != null) {
                        activeView.setVisibility(8);
                    }
                    InterfaceC1861020yQ5 streak = longPressPanelIMShareView.getStreak();
                    if (streak != null) {
                        streak.setViewVisibility(8);
                    }
                    ImageView airplaneView = longPressPanelIMShareView.getAirplaneView();
                    if (airplaneView != null) {
                        airplaneView.setVisibility(8);
                    }
                    ImageView airplaneView2 = longPressPanelIMShareView.getAirplaneView();
                    if (airplaneView2 != null) {
                        parent3 = airplaneView2.getParent();
                    } else {
                        parent3 = null;
                    }
                    if ((parent3 instanceof ViewGroup) && (view5 = (View) parent3) != null) {
                        view5.setVisibility(8);
                    }
                    TextView sendMsgView = longPressPanelIMShareView.getSendMsgView();
                    if (sendMsgView != null) {
                        parent4 = sendMsgView.getParent();
                    }
                    if ((parent4 instanceof ViewGroup) && (view4 = (View) parent4) != null) {
                        view4.setVisibility(0);
                    }
                }
            } else {
                TextView titleView2 = longPressPanelIMShareView.getTitleView();
                if (titleView2 != null) {
                    titleView2.setVisibility(0);
                }
                ImageView userActiveStatusView = longPressPanelIMShareView.getUserActiveStatusView();
                if (userActiveStatusView != null) {
                    userActiveStatusView.setVisibility(8);
                }
                LIZIZ(longPressPanelIMShareView, iMContact);
                ImageView airplaneView3 = longPressPanelIMShareView.getAirplaneView();
                if (airplaneView3 != null) {
                    parent = airplaneView3.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof ViewGroup) && (view3 = (View) parent) != null) {
                    view3.setVisibility(0);
                }
                ImageView airplaneView4 = longPressPanelIMShareView.getAirplaneView();
                if (airplaneView4 != null) {
                    airplaneView4.setVisibility(0);
                }
                ImageView airplaneView5 = longPressPanelIMShareView.getAirplaneView();
                if (airplaneView5 != null) {
                    parent2 = airplaneView5.getParent();
                } else {
                    parent2 = null;
                }
                if ((parent2 instanceof ViewGroup) && (view2 = (View) parent2) != null) {
                    view2.setVisibility(8);
                }
                ImageView airplaneView6 = longPressPanelIMShareView.getAirplaneView();
                if (airplaneView6 != null) {
                    airplaneView6.setVisibility(8);
                }
                LIZIZ(longPressPanelIMShareView, iMContact);
                TextView sendMsgView2 = longPressPanelIMShareView.getSendMsgView();
                if (sendMsgView2 != null) {
                    parent4 = sendMsgView2.getParent();
                }
                if ((parent4 instanceof ViewGroup) && (view = (View) parent4) != null) {
                    view.setVisibility(8);
                }
            }
            longPressPanelIMShareView.setShareState(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LongPressPanelUserIMShareViewManager(LongPressPanelParams params, C1090680eNb pUIManager, List<IMContact> data, Function2<? super LongPressPanelIMShareView, ? super Map<String, String>, Unit> function2) {
        MutableLiveData<List<IMContact>> mutableLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = params;
        this.LIZIZ = pUIManager;
        this.LIZJ = data;
        this.LIZLLL = function2;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(234));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(235));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(236));
        SocialIMViewModel socialIMViewModelLJ = pUIManager.LIZIZ.LJ();
        if (socialIMViewModelLJ != null && (mutableLiveData = socialIMViewModelLJ.d) != null) {
            mutableLiveData.setValue(data);
        }
    }
}
