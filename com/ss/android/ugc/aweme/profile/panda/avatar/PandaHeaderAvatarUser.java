package com.ss.android.ugc.aweme.profile.panda.avatar;

import X.AnonymousClass1087;
import X.C018I;
import X.C0VSS;
import X.C0ZTR;
import X.C0ZTY;
import X.C10K4;
import X.C10RI;
import X.C10W6;
import X.C1281390jLC;
import X.C161900cw;
import X.C1883240yzv;
import X.C1883960z15;
import X.C19297110Us;
import X.C19348710g6;
import X.C19498111Aa;
import X.C19498311Ac;
import X.C1AUM;
import X.C1AVY;
import X.C207700kK;
import X.C21606319aM;
import X.C2227308hI;
import X.C2371109As;
import X.C290730BKy;
import X.C916150Zq6;
import X.C930890aDs;
import X.InterfaceC19498211Ab;
import X.InterfaceC916180Zq9;
import Y.AConsumerS106S0100000_19;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.clonex.CloneXSmartAvatarView;
import com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.avatarPreview.AvatarPreviewState;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateRequest;
import com.ss.android.ugc.aweme.live.settings.PrecisePandaHeaderEnterLiveOpt;
import com.ss.android.ugc.aweme.profile.experiment.ProfileAvatarPreviewOptConfig;
import com.ss.android.ugc.aweme.profile.model.FormatData;
import com.ss.android.ugc.aweme.profile.model.ProfileShareAwemeListViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser;
import com.ss.android.ugc.aweme.profile.panda.core.ObserveUserType;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaHeaderLiveUtils;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.sharer.panelmodel.view.RoundLayout;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ZoomAnimationUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS123S0101000_19;
import kotlin.jvm.internal.ALambdaS157S0400000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class PandaHeaderAvatarUser extends PandaHeaderAvatar implements InterfaceC916180Zq9 {
    public final String I = "PandaHeaderAvatarUser";

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11826J = LazyKt__LazyJVMKt.lazy((PandaHeaderAvatarUser$isEnterOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser$isEnterOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(PrecisePandaHeaderEnterLiveOpt.INSTANCE.enablePrePullStream());
        }
    });
    public boolean K;
    public InterfaceC19498211Ab L;
    public long M;
    public Room N;

    /* renamed from: O, reason: collision with root package name */
    public View f11827O;
    public Disposable P;

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.I;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        InterfaceC19498211Ab interfaceC19498211Ab = this.L;
        if (interfaceC19498211Ab != null) {
            interfaceC19498211Ab.unbind();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        User user = this.v;
        if (user != null) {
            LJL(user.isLive(), false, PandaHeaderAvatar.DisplayLiveSource.RESUME);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar, X.C10TV
    public final void LJJIIZI() {
        super.LJJIIZI();
        InterfaceC19498211Ab interfaceC19498211Ab = this.L;
        if (interfaceC19498211Ab != null) {
            interfaceC19498211Ab.unbind();
        }
        RoundLayout roundLayout = this.u;
        if (roundLayout != null) {
            roundLayout.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    public final void LJLLILLLL() {
        String str;
        User user = this.v;
        if (user == null) {
            return;
        }
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        String requestId = user.getRequestId();
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        if (c19348710g6LJJJJLL != null) {
            str = c19348710g6LJJJJLL.LJJIIZI;
        } else {
            str = null;
        }
        C930890aDs.LJIIIIZZ(0, user.roomId, fragmentActivityLJJIJIIJI, requestId, str, false);
        BasePandaFragment basePandaFragmentLJJJIL = LJJJIL();
        if (basePandaFragmentLJJJIL instanceof UserPandaFragment) {
            UserPandaFragment userPandaFragment = (UserPandaFragment) basePandaFragmentLJJJIL;
            if (userPandaFragment.KV()) {
                boolean z = userPandaFragment.x;
                Lazy lazy = PandaHeaderLiveUtils.LIZ;
                PandaHeaderLiveUtils.LIZIZ(user, LJJJJLL(), LJJIJLIJ(), z, this.n, LJJIL());
            }
        }
    }

    @Override // X.InterfaceC916180Zq9
    public final void onDataReady() {
        if (this.f11827O == null) {
            return;
        }
        RoundLayout roundLayout = this.u;
        if (roundLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(roundLayout);
        }
        RoundLayout roundLayout2 = this.u;
        if (roundLayout2 != null) {
            roundLayout2.addView(this.f11827O, -1, -1);
        }
        if (this.y) {
            InterfaceC19498211Ab interfaceC19498211Ab = this.L;
            if (interfaceC19498211Ab != null) {
                interfaceC19498211Ab.LIZJ(this.v, true);
            }
            Disposable disposable = this.P;
            if (disposable != null) {
                disposable.dispose();
            }
            ProfileAvatarPreviewOptConfig profileAvatarPreviewOptConfig = C19498311Ac.LIZ;
            if (profileAvatarPreviewOptConfig != null && profileAvatarPreviewOptConfig.getPlaySecond() > 0) {
                this.P = Observable.just(this).delay(profileAvatarPreviewOptConfig.getPlaySecond(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS922S0100000_38(this, 707), 196));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    public final void LJLJL() {
        ZoomAnimationUtils.ZoomInfo zoomInfoLIZ;
        String str;
        long ownerUid;
        String str2;
        long formatId;
        long botId;
        Aweme aweme;
        String str3;
        AwemeRawAd awemeRawAdLIZIZ;
        int i;
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null) {
            return;
        }
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        String str4 = ProfileManager.VERSION;
        if (c19348710g6LJJJJLL != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("to_user_id", c19348710g6LJJJJLL.LJJIIZI);
            AnonymousClass1087 anonymousClass1087 = IAvatarDecorationViewService.LIZ;
            User user = this.v;
            anonymousClass1087.getClass();
            if (!AnonymousClass1087.LIZIZ(user)) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            if (str3.length() > 0) {
                eventMapBuilderNewBuilder.appendParam("with_decoration", str3);
                eventMapBuilderNewBuilder.appendParam("previous_page", c19348710g6LJJJJLL.LJI);
            }
            Aweme aweme2 = getAweme();
            if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                eventMapBuilderNewBuilder.appendParam("cid", String.valueOf(awemeRawAdLIZIZ.getCreativeId()));
                eventMapBuilderNewBuilder.appendParam("log_extra", awemeRawAdLIZIZ.getLogExtra());
                User user2 = this.v;
                if (user2 != null && user2.isLive()) {
                    i = 1;
                } else {
                    i = 0;
                }
                eventMapBuilderNewBuilder.appendParam("enter_live", i);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_profile_photo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser", "com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser", "handleClickHeaderImage", "()V", "0");
        }
        User user3 = this.v;
        if (user3 != null) {
            Bundle bundle = null;
            String str5 = null;
            if (user3.isLive() && !C10W6.LJIJJ(user3)) {
                if (c19348710g6LJJJJLL != null) {
                    aweme = c19348710g6LJJJJLL.LIZIZ;
                } else {
                    aweme = null;
                }
                if (!PandaHeaderAvatar.LJJLJ(aweme)) {
                    C1281390jLC c1281390jLC = new C1281390jLC("others_homepage", "others_photo", "");
                    Lazy lazy = PandaHeaderLiveUtils.LIZ;
                    PandaHeaderLiveUtils.LIZ(user3, c1281390jLC, new ALambdaS157S0400000_38(this, c19348710g6LJJJJLL, user3, c1281390jLC, 1), new ALambdaS157S0400000_38(this, c19348710g6LJJJJLL, user3, c1281390jLC, 2));
                    return;
                }
            }
            if (C21606319aM.LJI(user3, LJJIJIIJIL())) {
                Bundle bundle2 = new Bundle();
                FormatData data = user3.formatData();
                if (data != null) {
                    ownerUid = data.getOwnerUid();
                } else {
                    ownerUid = 0;
                }
                bundle2.putLong("format_owner_id", ownerUid);
                Bundle bundle3 = new Bundle();
                bundle3.putString("enter_from", "others_homepage");
                bundle3.putString("enter_method", "click_pp_head");
                if (c19348710g6LJJJJLL != null) {
                    str2 = c19348710g6LJJJJLL.LIZJ;
                } else {
                    str2 = null;
                }
                bundle3.putString("format_group_id", str2);
                if (c19348710g6LJJJJLL != null) {
                    str5 = c19348710g6LJJJJLL.LJI;
                }
                bundle3.putString("previous_page", str5);
                FormatData data2 = user3.formatData();
                if (data2 != null) {
                    formatId = data2.getFormatId();
                } else {
                    formatId = 0;
                }
                FormatData data3 = user3.formatData();
                if (data3 != null) {
                    botId = data3.getBotId();
                } else {
                    botId = 0;
                }
                C21606319aM.LIZ(fragmentActivityLJJIJIIJI, formatId, botId, bundle2, bundle3);
                return;
            }
            C1AVY c1avy = C1AVY.b;
            if (c1avy.LIZ()) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", "others_homepage");
                eventMapBuilderNewBuilder2.appendParam("enter_method", "click_head");
                eventMapBuilderNewBuilder2.appendParam("relation_tag", user3.getFollowStatus());
                eventMapBuilderNewBuilder2.appendParam("to_user_id", user3.getUid());
                User userLIZJ = C10W6.LIZJ();
                Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
                if (!c1avy.LJIIL(userLIZJ)) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder2.appendParam("has_avatar", str);
                if (!c1avy.LJIIL(user3)) {
                    str4 = "0";
                }
                eventMapBuilderNewBuilder2.appendParam("is_avatar", str4);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_profile_icon", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser", "com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser", "handleClickHeaderImage", "()V", "0");
            } else {
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam("enter_from", "others_homepage");
                eventMapBuilderNewBuilder3.appendParam("enter_method", "click_head");
                eventMapBuilderNewBuilder3.appendParam("relation_tag", user3.getFollowStatus());
                eventMapBuilderNewBuilder3.appendParam("to_user_id", user3.getUid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_profile_icon", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser", "com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser", "handleClickHeaderImage", "()V", "0");
            }
            SmartAvatarBorderView smartAvatarBorderView = this.j;
            if ((!C10RI.LJIILIIL(LJJIJIIJI())) && smartAvatarBorderView != null && !user3.avatarUpdateReminder() && !NetworkUtils.isNetworkAvailable(fragmentActivityLJJIJIIJI)) {
                DmtToast.makeNegativeToast(fragmentActivityLJJIJIIJI, R.string.network_unavailable).show();
                return;
            }
            if (c1avy.LJIIL(user3)) {
                C1AUM c1aum = C1AUM.LIZIZ;
                User userLIZJ2 = C10W6.LIZJ();
                Intrinsics.checkNotNullExpressionValue(userLIZJ2, "getCurUser(...)");
                c1aum.LJIIJJI(fragmentActivityLJJIJIIJI, userLIZJ2, user3, "others_homepage", "others_profile", null);
                return;
            }
            SmartAvatarBorderView smartAvatarBorderView2 = this.j;
            if (smartAvatarBorderView2 != null) {
                smartAvatarBorderView2.setTransitionName("avatar_transition");
            }
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putStringArray("uri", C10W6.LJIIIIZZ(C10W6.LIZ(user3)));
            SmartAvatarBorderView smartAvatarBorderView3 = this.j;
            if (smartAvatarBorderView3 != null) {
                zoomInfoLIZ = ZoomAnimationUtils.LIZ(smartAvatarBorderView3);
            } else {
                zoomInfoLIZ = null;
            }
            c0vss.LIZ.putParcelable("extra_zoom_info", zoomInfoLIZ);
            c0vss.LIZ.putBoolean("extra_show_new_style", true);
            c0vss.LIZ.putBoolean("extra_is_digged", this.K);
            c0vss.LIZ.putSerializable("share_info", user3);
            c0vss.LIZ.putStringArray("aweme_list", ((ProfileShareAwemeListViewModel) ViewModelProviders.of(fragmentActivityLJJIJIIJI).get(ProfileShareAwemeListViewModel.class)).awemeAidList);
            Bundle bundle4 = c0vss.LIZ;
            SmartAvatarBorderView smartAvatarBorderView4 = this.j;
            if (smartAvatarBorderView4 != null) {
                bundle = ActivityOptionsCompat.makeSceneTransitionAnimation(fragmentActivityLJJIJIIJI, smartAvatarBorderView4, "avatar_transition").toBundle();
            }
            HeaderDetailActivity.q4(fragmentActivityLJJIJIIJI, bundle4, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar, X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.LJJJZ(user);
        this.K = user.getAvatarIsDigged();
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    public final void LJLIIIL(UrlModel urlModel) {
        UrlModel urlModel2;
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        final CloneXSmartAvatarView cloneXSmartAvatarView = this.k;
        if (cloneXSmartAvatarView == null) {
            return;
        }
        Object tag = cloneXSmartAvatarView.getTag();
        if (tag instanceof UrlModel) {
            urlModel2 = (UrlModel) tag;
        } else {
            urlModel2 = null;
        }
        if (!C19498111Aa.LIZ(urlModel2, urlModel)) {
            cloneXSmartAvatarView.setTag(urlModel);
            C1883240yzv.LIZ(cloneXSmartAvatarView, urlModel, this.e, new C1883960z15() { // from class: X.11Af
                @Override // X.C1883970z16, com.facebook.drawee.controller.ControllerListener
                public final void onRelease(String str) {
                    cloneXSmartAvatarView.setTag(null);
                }

                @Override // X.C1883970z16, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    cloneXSmartAvatarView.setTag(null);
                }
            });
        }
    }

    @Subscribe
    public final void onDiggStatusChanged(C2371109As event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == null) {
            return;
        }
        User user = this.v;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (TextUtils.equals(uid, event.LIZIZ)) {
            this.K = event.LIZ;
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    public final void LJJZZIII(User user) {
        SmartImageView smartImageView;
        FormatData data;
        if (user != null && !user.isLive() && C21606319aM.LJI(user, LJJIJIIJIL()) && (smartImageView = this.f11822m) != null && (data = user.formatData()) != null) {
            if (smartImageView.getVisibility() != 0) {
                smartImageView.setVisibility(0);
            }
            C21606319aM.LJFF(smartImageView, false, data.getFormatStatus());
            SmartAvatarBorderView smartAvatarBorderView = this.j;
            if (smartAvatarBorderView != null) {
                smartAvatarBorderView.setBackgroundResource(0);
            }
            SmartAvatarBorderView smartAvatarBorderView2 = this.j;
            if (smartAvatarBorderView2 != null) {
                smartAvatarBorderView2.setPadding(0, 0, 0, 0);
            }
            SmartAvatarBorderView smartAvatarBorderView3 = this.j;
            if (smartAvatarBorderView3 != null) {
                smartAvatarBorderView3.setContentDescription(ResUtilKt.getString(R.string.__res_0x7f116d0b));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    public final void LJLIIL(UrlModel urlModel) {
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null) {
            return;
        }
        LJJJIL();
        if (urlModel != null && isViewValid()) {
            if (this.A == -1) {
                this.A = (int) UIUtils.dip2Px(fragmentActivityLJJIJIIJI, 100.0f);
            }
            SmartAvatarBorderView smartAvatarBorderView = this.j;
            if (smartAvatarBorderView != null) {
                smartAvatarBorderView.setPlaceholderImage(R.drawable.ic_img_signin_defaultavatar);
            }
            final LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(102));
            int i = this.A;
            lightenImageRequestBuilderLoad.resize(i, i);
            lightenImageRequestBuilderLoad.callerId(this.e);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.into(this.j);
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.11AZ
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    lightenImageRequestBuilderLoad.display();
                    this.LJLLI(null, true, false);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    String message;
                    PandaHeaderAvatarUser pandaHeaderAvatarUser = this;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    pandaHeaderAvatarUser.LJLLI(String.valueOf(message), false, false);
                }
            });
        }
    }

    @Override // X.InterfaceC916180Zq9
    public final void LJIL(AvatarPreviewState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C0ZTY.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3 && i != 4) {
                if (i != 5) {
                    if (i == 7) {
                        RoundLayout roundLayout = this.u;
                        if (roundLayout != null) {
                            roundLayout.setVisibility(8);
                        }
                        User user = this.v;
                        if (user != null) {
                            user.setBlocked(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                RoundLayout roundLayout2 = this.u;
                if (roundLayout2 != null) {
                    roundLayout2.setVisibility(8);
                }
                if (this.v == null) {
                    return;
                }
                LJL(false, false, PandaHeaderAvatar.DisplayLiveSource.PREVIEW_END);
                return;
            }
            RoundLayout roundLayout3 = this.u;
            if (roundLayout3 == null) {
                return;
            }
            roundLayout3.setVisibility(8);
            return;
        }
        RoundLayout roundLayout4 = this.u;
        if (roundLayout4 != null && roundLayout4.getVisibility() == 0) {
            return;
        }
        RoundLayout roundLayout5 = this.u;
        if (roundLayout5 != null) {
            roundLayout5.setVisibility(0);
        }
        this.C = true;
        User user2 = this.v;
        if (user2 == null) {
            return;
        }
        long j = user2.roomId;
        String uid = user2.getUid();
        String requestId = user2.getRequestId();
        if (requestId == null) {
            Aweme aweme = getAweme();
            if (aweme != null) {
                requestId = aweme.getRequestId();
            } else {
                requestId = null;
            }
        }
        HashMap map = new HashMap();
        map.put("enter_from_merge", "others_homepage");
        map.put("enter_method", "others_photo");
        map.put("action_type", "click");
        map.put("room_id", String.valueOf(j));
        map.put("anchor_id", uid);
        map.put("request_id", requestId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_preview_head_show", map, "com.ss.android.ugc.aweme.story.live.LiveLogger", "com.ss.android.ugc.aweme.story.live.LiveLogger", "previewHeadShow", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    public final void LJZI(PandaEventViewModel.PageVisibleChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.LJZI(event);
        if (C161900cw.LIZ) {
            if (event.isVisible()) {
                if (this.P == null || event.pageChangeBySwipOrPage == 0) {
                    InterfaceC19498211Ab interfaceC19498211Ab = this.L;
                    if (interfaceC19498211Ab != null) {
                        interfaceC19498211Ab.LIZJ(this.v, true);
                    }
                    InterfaceC19498211Ab interfaceC19498211Ab2 = this.L;
                    if (interfaceC19498211Ab2 != null) {
                        interfaceC19498211Ab2.LIZJ(this.v, true);
                    }
                    Disposable disposable = this.P;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    ProfileAvatarPreviewOptConfig profileAvatarPreviewOptConfig = C19498311Ac.LIZ;
                    if (profileAvatarPreviewOptConfig != null && profileAvatarPreviewOptConfig.getPlaySecond() > 0) {
                        this.P = Observable.just(this).delay(profileAvatarPreviewOptConfig.getPlaySecond(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS922S0100000_38(this, 708), 196));
                        return;
                    }
                    return;
                }
                return;
            }
            Disposable disposable2 = this.P;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            InterfaceC19498211Ab interfaceC19498211Ab3 = this.L;
            if (interfaceC19498211Ab3 == null) {
                return;
            }
            interfaceC19498211Ab3.stopPlay();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar, X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewLJJJJZI = super.LJJJJZI(viewGroup, activity);
        LJLLLL();
        LJJLIIIJLJLI(ObserveUserType.FULL_USER, new AObjectS175S0100000_38(this, 122));
        return viewLJJJJZI;
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    public final void LJL(boolean z, boolean z2, PandaHeaderAvatar.DisplayLiveSource source) throws NumberFormatException {
        User user;
        Aweme aweme;
        Context context;
        Long lValueOf;
        Long lValueOf2;
        String resolution;
        User user2;
        String uid;
        long j;
        String uid2;
        Intrinsics.checkNotNullParameter(source, "source");
        if (C10W6.LJIJJ(this.v) || (user = this.v) == null) {
            return;
        }
        if (C10W6.LJJI(user)) {
            this.z = C19297110Us.LIZLLL(0, user);
        }
        if (C10W6.LJIL(user) && !C207700kK.LIZ()) {
            z = false;
        }
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        Long lValueOf3 = null;
        c0ztrLIZIZ = null;
        C0ZTR c0ztrLIZIZ = null;
        if (c19348710g6LJJJJLL != null) {
            aweme = c19348710g6LJJJJLL.LIZIZ;
        } else {
            aweme = null;
        }
        if (!PandaHeaderAvatar.LJJLJ(aweme) && z && this.y) {
            LJLLL();
            if (source != PandaHeaderAvatar.DisplayLiveSource.LIVE_LIFE && (user2 = this.v) != null && (uid = user2.getUid()) != null && uid.length() != 0) {
                LiveStateRequest.Builder builder = new LiveStateRequest.Builder();
                User user3 = this.v;
                if (user3 != null && (uid2 = user3.getUid()) != null) {
                    j = Long.parseLong(uid2);
                } else {
                    j = 0;
                }
                builder.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(j)));
                builder.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(8));
                builder.LJIIIZ = new ALambdaS123S0101000_19(this, 8, 4);
                LiveOuterService.LLLLLLIL().LLLIILIL().getClass();
                if (C018I.LIZ) {
                    builder.LIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIIIZZ(getAweme()))));
                    builder.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIL(getAweme()))));
                }
                LiveOuterService.LLLLLLIL().LLLIILIL().LIZLLL(new LiveStateRequest(builder));
            }
            if (source != PandaHeaderAvatar.DisplayLiveSource.RESUME) {
                if (!C161900cw.LIZ) {
                    String str = this.e;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.I);
                    sb.append(" ProfileAvatarPreviewStreamExp disablele, cancel request");
                    ALogger.i(str, StringBuilderCache.release(sb));
                    return;
                }
                if (!user.isBlock && !user.isBlocked()) {
                    FrameLayout frameLayout = this.g;
                    if (frameLayout != null) {
                        context = frameLayout.getContext();
                    } else {
                        context = null;
                    }
                    long jLJFF = DataTransferHelperKt.LJFF(user.getUid());
                    Room roomLIZ = C290730BKy.LIZ(user.roomData);
                    if (context != null && jLJFF != 0 && roomLIZ != null && roomLIZ.getId() != 0 && roomLIZ.getStreamId() != 0) {
                        InterfaceC19498211Ab interfaceC19498211AbLLIZ = this.L;
                        if (interfaceC19498211AbLLIZ == null) {
                            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                            if (iLiveOuterServiceLLLLLLIL != null) {
                                interfaceC19498211AbLLIZ = iLiveOuterServiceLLLLLLIL.LLIZ(context);
                                if (interfaceC19498211AbLLIZ != null) {
                                    c0ztrLIZIZ = interfaceC19498211AbLLIZ.LIZIZ();
                                }
                            } else {
                                interfaceC19498211AbLLIZ = null;
                            }
                            this.f11827O = c0ztrLIZIZ;
                        } else {
                            interfaceC19498211AbLLIZ.unbind();
                        }
                        ProfileAvatarPreviewOptConfig profileAvatarPreviewOptConfig = C19498311Ac.LIZ;
                        if (profileAvatarPreviewOptConfig == null || (resolution = profileAvatarPreviewOptConfig.getResolution()) == null) {
                            resolution = "";
                        }
                        C916150Zq6 c916150Zq6 = new C916150Zq6(null, true, resolution, false, false, 25);
                        if (interfaceC19498211AbLLIZ != null) {
                            interfaceC19498211AbLLIZ.LIZ(roomLIZ, c916150Zq6, this);
                        }
                        this.L = interfaceC19498211AbLLIZ;
                        this.M = jLJFF;
                        this.N = roomLIZ;
                        this.C = false;
                        return;
                    }
                    String str2 = this.e;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("data is invalid, cancel request, context=");
                    sb2.append(context);
                    sb2.append(", userId=");
                    sb2.append(jLJFF);
                    sb2.append(", roomDataId=");
                    if (roomLIZ != null) {
                        lValueOf = Long.valueOf(roomLIZ.getId());
                    } else {
                        lValueOf = null;
                    }
                    sb2.append(lValueOf);
                    sb2.append(", streamId=");
                    if (roomLIZ != null) {
                        lValueOf2 = Long.valueOf(roomLIZ.getStreamId());
                    } else {
                        lValueOf2 = null;
                    }
                    sb2.append(lValueOf2);
                    sb2.append(", _userIdForPreview=");
                    sb2.append(this.M);
                    sb2.append(", _roomData?.id=");
                    Room room = this.N;
                    if (room != null) {
                        lValueOf3 = Long.valueOf(room.getId());
                    }
                    sb2.append(lValueOf3);
                    ALogger.i(str2, StringBuilderCache.release(sb2));
                    return;
                }
                String str3 = this.e;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.I);
                sb3.append(" user is blocked, cancel request");
                ALogger.i(str3, StringBuilderCache.release(sb3));
                return;
            }
            return;
        }
        LJLLJ();
    }
}
