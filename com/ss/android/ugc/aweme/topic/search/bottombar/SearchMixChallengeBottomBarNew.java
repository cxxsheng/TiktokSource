package com.ss.android.ugc.aweme.topic.search.bottombar;

import X.C0XNL;
import X.C1074800dxz;
import X.C1344930kzg;
import X.C1HJ5;
import X.C1HJ9;
import X.C1HJJ;
import X.C1HJK;
import X.C1HJL;
import X.C1HJT;
import X.C1HJV;
import X.C1HJW;
import X.C2236221CXp;
import X.C2359781HIv;
import X.C2359791HIw;
import X.InterfaceC1171580gU5;
import X.InterfaceC2359831HJa;
import X.InterfaceC675460QUr;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS87S0100000_51;
import Y.AObjectS82S0200000_26;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.category.utils.LazySuspend;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.shoot.ShootAlbumCallback;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.ComposerType;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.global.ButtonInfo;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew;
import com.ss.android.ugc.aweme.topic.search.shoot.PublishCallbackDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class SearchMixChallengeBottomBarNew extends LinearLayout {
    public final C1HJ5 a;
    public final C1HJK b;
    public final Lazy c;
    public final Lazy d;
    public View e;
    public View f;
    public View g;
    public DmtTextView h;
    public boolean i;
    public final Map<String, String> j;
    public final Lazy k;
    public final ACListenerS87S0100000_51 l;

    /* renamed from: m, reason: collision with root package name */
    public final String f13637m;
    public final ShootAlbumCallback n;
    public PublishCallback o;
    public final LazySuspend<ICallbackService> p;
    public boolean q;

    private final C1HJL getCommonSubTabViewModel() {
        return (C1HJL) this.d.getValue();
    }

    private final InterfaceC2359831HJa getSearchHotSpotPublishViewModel() {
        return (InterfaceC2359831HJa) this.c.getValue();
    }

    private final C1HJW getSearchResultViewModel() {
        return (C1HJW) this.k.getValue();
    }

    public final BottomBarConfig getBottomBarConfig() {
        C1HJL commonSubTabViewModel = getCommonSubTabViewModel();
        if (commonSubTabViewModel != null) {
            return commonSubTabViewModel.LIZLLL();
        }
        return null;
    }

    private final String getShootEnterMethod() {
        String searchFrom;
        SearchResultParam searchResultParamLJJ;
        C1HJW searchResultViewModel = getSearchResultViewModel();
        if (searchResultViewModel != null && (searchResultParamLJJ = searchResultViewModel.LJJ()) != null) {
            searchFrom = searchResultParamLJJ.getSearchFrom();
        } else {
            searchFrom = null;
        }
        if (!InterfaceC1171580gU5.LIZIZ.contains(searchFrom) && !Intrinsics.areEqual("homepage_challenge", searchFrom)) {
            return "click_hashtag";
        }
        return "search_keyword";
    }

    private final void setPublishCallbackDelegate(PublishCallback publishCallback) {
        this.o = publishCallback;
        this.n.setPublishCallback(new PublishCallbackDelegate(publishCallback));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.bo.SearchMixChallengeBottomBarNew", "com_ss_android_ugc_aweme_topic_search_bottombar_SearchMixChallengeBottomBarNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C1344930kzg c1344930kzg) {
        BottomBarConfig bottomBarConfig = getBottomBarConfig();
        if (bottomBarConfig == null) {
            return;
        }
        final String hashtagAlbumCellCameraIcon = bottomBarConfig.getHashtagAlbumCellCameraIcon();
        if (hashtagAlbumCellCameraIcon != null && !StringsKt__StringsKt.isBlank(hashtagAlbumCellCameraIcon)) {
            c1344930kzg.LJJIIJ = CreationDslKt.flowConfig(AFLambdaS365S0000000_12.get$arr$(900));
            final C1344930kzg c1344930kzgLIZJ = LIZJ(ComposerType.VIDEO_TYPE);
            Map<String, String> map = c1344930kzgLIZJ.LJJIII;
            Pair pair = TuplesKt.to("is_hashtag_camera_kit", ProfileManager.VERSION);
            map.put(pair.getFirst(), pair.getSecond());
            this.n.setCallbackAlbumFirstItemView(new InterfaceC675460QUr(hashtagAlbumCellCameraIcon, c1344930kzgLIZJ) { // from class: com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew$appendAlbumCustomCellConfig$2
                public final String LIZ;
                public final /* synthetic */ C1344930kzg LIZIZ;

                @Override // X.InterfaceC675460QUr
                public final String getIconUrl() {
                    return this.LIZ;
                }

                {
                    this.LIZIZ = c1344930kzgLIZJ;
                    this.LIZ = hashtagAlbumCellCameraIcon;
                }

                @Override // X.InterfaceC675460QUr
                public final void LIZ(Activity activity, Creation outCreation) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outCreation, "outCreation");
                    this.LIZIZ.LJJIIJ = CreationDslKt.flowConfig(new ALambdaS896S0100000_12(outCreation, 1081));
                    C2359791HIw.LIZJ.LIZ(activity, this.LIZIZ);
                }
            });
            return;
        }
        this.n.setCallbackAlbumFirstItemView(null);
    }

    public final void LJFF(boolean z) {
        this.i = false;
        if (z) {
            View view = this.e;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.f;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.g;
            if (view3 != null) {
                view3.setVisibility(4);
            }
        } else {
            View view4 = this.e;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
        BottomBarConfig bottomBarConfig = getBottomBarConfig();
        if (bottomBarConfig != null && bottomBarConfig.getInteractionStyle() == 1) {
            animate().translationY(0.0f).setInterpolator(new AccelerateInterpolator(3.0f)).setDuration(0L).start();
        }
    }

    public static ComposerType LIZLLL(BottomBarConfig bottomBarConfig) {
        String moduleId;
        Integer publishType;
        ButtonInfo buttonInfo;
        Integer publishTypeForce = null;
        if (bottomBarConfig != null && (buttonInfo = bottomBarConfig.getButtonInfo()) != null) {
            publishTypeForce = buttonInfo.getPublishTypeForce();
        }
        if (publishTypeForce != null && publishTypeForce.intValue() == 2) {
            return ComposerType.ALBUM_TYPE;
        }
        if (publishTypeForce != null && publishTypeForce.intValue() == 1) {
            return ComposerType.VIDEO_TYPE;
        }
        if (bottomBarConfig != null && (publishType = bottomBarConfig.getPublishType()) != null) {
            if (publishType.intValue() == 1) {
                return ComposerType.ALBUM_TYPE;
            }
            if (publishType.intValue() == 0) {
                return ComposerType.VIDEO_TYPE;
            }
        }
        if (!C2236221CXp.LIZ) {
            return ComposerType.VIDEO_TYPE;
        }
        if (bottomBarConfig == null) {
            return ComposerType.VIDEO_TYPE;
        }
        ButtonInfo buttonInfo2 = bottomBarConfig.getButtonInfo();
        if (buttonInfo2 != null && (moduleId = buttonInfo2.getModuleId()) != null && moduleId.length() != 0) {
            ButtonInfo buttonInfo3 = bottomBarConfig.getButtonInfo();
            if (buttonInfo3 != null && buttonInfo3.getModuleType() == 1) {
                return ComposerType.ALBUM_TYPE;
            }
            ButtonInfo buttonInfo4 = bottomBarConfig.getButtonInfo();
            if (buttonInfo4 != null && buttonInfo4.getModuleType() == 2) {
                return ComposerType.ALBUM_TYPE;
            }
            return ComposerType.VIDEO_TYPE;
        }
        return ComposerType.VIDEO_TYPE;
    }

    public final void LIZIZ(BottomBarConfig bottomBarConfig) {
        boolean z;
        int i;
        Integer hashtagShootIconStyle;
        String string;
        if (bottomBarConfig == null) {
            LJFF(false);
            return;
        }
        if (bottomBarConfig.isShow() && bottomBarConfig.getStyle() == 3) {
            z = true;
        } else {
            z = false;
        }
        LJFF(z);
        if (z && bottomBarConfig.getStyle() == 3) {
            InterfaceC2359831HJa searchHotSpotPublishViewModel = getSearchHotSpotPublishViewModel();
            if (searchHotSpotPublishViewModel != null) {
                searchHotSpotPublishViewModel.LIZJ();
            }
            DmtTextView dmtTextView = this.h;
            if (dmtTextView != null) {
                String buttonText = bottomBarConfig.getButtonText();
                if (buttonText != null && !StringsKt__StringsKt.isBlank(buttonText)) {
                    string = String.valueOf(bottomBarConfig.getButtonText());
                } else {
                    string = getContext().getString(R.string.__res_0x7f117853);
                }
                dmtTextView.setText(string);
            }
            BottomBarConfig bottomBarConfig2 = getBottomBarConfig();
            if (bottomBarConfig2 != null && (hashtagShootIconStyle = bottomBarConfig2.getHashtagShootIconStyle()) != null && hashtagShootIconStyle.intValue() == 1) {
                i = R.drawable.__res_0x7f085573;
            } else {
                i = R.drawable.__res_0x7f085572;
            }
            DmtTextView dmtTextView2 = this.h;
            if (dmtTextView2 != null) {
                dmtTextView2.setCompoundDrawablesWithIntrinsicBounds(i, 0, 0, 0);
            }
            View view = this.f;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this.l, 1180));
            }
            View view2 = this.g;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(view2, this.l, 1181));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b0 A[PHI: r3
      0x01b0: PHI (r3v9 java.lang.String) = (r3v4 java.lang.String), (r3v10 java.lang.String) binds: [B:94:0x01ae, B:92:0x01ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b6 A[PHI: r3
      0x01b6: PHI (r3v8 java.lang.String) = (r3v4 java.lang.String), (r3v9 java.lang.String) binds: [B:94:0x01ae, B:96:0x01b4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1344930kzg LIZJ(com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.ComposerType r15) {
        /*
            Method dump skipped, instructions count: 907
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew.LIZJ(com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.ComposerType):X.0kzg");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(boolean r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew$registerCreationCallback$1
            if (r0 == 0) goto L6b
            r5 = r8
            com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew$registerCreationCallback$1 r5 = (com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew$registerCreationCallback$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6b
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L3d
            if (r0 == r1) goto L35
            if (r0 != r2) goto L71
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew r0 = (com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew) r0
            kotlin.ResultKt.throwOnFailure(r4)
        L29:
            com.ss.android.ugc.aweme.services.composer.ICallbackService r4 = (com.ss.android.ugc.aweme.services.composer.ICallbackService) r4
            if (r4 == 0) goto L32
            java.lang.String r0 = r0.f13637m
            r4.removeCallback(r0)
        L32:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L35:
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew r0 = (com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew) r0
            kotlin.ResultKt.throwOnFailure(r4)
            goto L50
        L3d:
            kotlin.ResultKt.throwOnFailure(r4)
            if (r7 == 0) goto L5c
            com.bytedance.ies.ugc.aweme.category.utils.LazySuspend<com.ss.android.ugc.aweme.services.composer.ICallbackService> r0 = r6.p
            r5.L$0 = r6
            r5.label = r1
            java.lang.Object r4 = r0.LIZ(r5)
            if (r4 != r3) goto L4f
            return r3
        L4f:
            r0 = r6
        L50:
            com.ss.android.ugc.aweme.services.composer.ICallbackService r4 = (com.ss.android.ugc.aweme.services.composer.ICallbackService) r4
            if (r4 == 0) goto L32
            java.lang.String r1 = r0.f13637m
            com.ss.android.ugc.aweme.challenge.shoot.ShootAlbumCallback r0 = r0.n
            r4.setCallback(r1, r0)
            goto L32
        L5c:
            com.bytedance.ies.ugc.aweme.category.utils.LazySuspend<com.ss.android.ugc.aweme.services.composer.ICallbackService> r0 = r6.p
            r5.L$0 = r6
            r5.label = r2
            java.lang.Object r4 = r0.LIZ(r5)
            if (r4 != r3) goto L69
            return r3
        L69:
            r0 = r6
            goto L29
        L6b:
            com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew$registerCreationCallback$1 r5 = new com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew$registerCreationCallback$1
            r5.<init>(r6, r8)
            goto L12
        L71:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew.LJ(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0hi6] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.1HJN] */
    public SearchMixChallengeBottomBarNew(C2359781HIv moduleContext, C1HJK callback) {
        C1HJ9 c1hj9LJJLIIIJJIZ;
        super(moduleContext.LIZ.LIZ);
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = moduleContext;
        this.b = callback;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 357));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 356));
        this.j = new LinkedHashMap();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 358));
        this.l = new ACListenerS87S0100000_51(this, 20);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchMixChallengeBottomBar#");
        sb.append(C1074800dxz.LIZIZ(this));
        this.f13637m = StringBuilderCache.release(sb);
        this.n = new ShootAlbumCallback();
        this.p = new LazySuspend<>(new SearchMixChallengeBottomBarNew$callbackService$1(this, null));
        Object context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1HJL commonSubTabViewModel = getCommonSubTabViewModel();
        if (commonSubTabViewModel != null) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            commonSubTabViewModel.LIZIZ((LifecycleOwner) context, new AObjectS82S0200000_26(context, this, 23));
        }
        C1HJJ c1hjj = (C1HJJ) moduleContext.LIZIZ.LIZ(C1HJJ.class);
        if (c1hjj != null && (c1hj9LJJLIIIJJIZ = c1hjj.LJJLIIIJJIZ()) != 0) {
            c1hj9LJJLIIIJJIZ.LIZ(new C1HJV(new C1HJT() { // from class: X.0hi6
                @Override // X.C1HJT
                public final void show() {
                    Integer numValueOf;
                    SearchMixChallengeBottomBarNew searchMixChallengeBottomBarNew = this.LIZ;
                    BottomBarConfig bottomBarConfig = searchMixChallengeBottomBarNew.getBottomBarConfig();
                    if (bottomBarConfig != null && (numValueOf = Integer.valueOf(bottomBarConfig.getInteractionStyle())) != null && numValueOf.intValue() != 0) {
                        if (numValueOf.intValue() == 1) {
                            searchMixChallengeBottomBarNew.animate().translationY(0.0f).setInterpolator(new AccelerateInterpolator(3.0f)).setDuration(500L).start();
                        } else {
                            numValueOf.intValue();
                        }
                    }
                }

                @Override // X.C1HJT
                public final void hide() {
                    Integer numValueOf;
                    final View view;
                    final View view2;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    final SearchMixChallengeBottomBarNew searchMixChallengeBottomBarNew = this.LIZ;
                    BottomBarConfig bottomBarConfig = searchMixChallengeBottomBarNew.getBottomBarConfig();
                    if (bottomBarConfig != null && (numValueOf = Integer.valueOf(bottomBarConfig.getInteractionStyle())) != null && numValueOf.intValue() != 0) {
                        int i = 0;
                        if (numValueOf != null) {
                            if (numValueOf.intValue() == 1) {
                                ViewPropertyAnimator viewPropertyAnimatorAnimate = searchMixChallengeBottomBarNew.animate();
                                int height = searchMixChallengeBottomBarNew.getHeight();
                                ViewGroup.LayoutParams layoutParams = searchMixChallengeBottomBarNew.getLayoutParams();
                                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                    i = marginLayoutParams.bottomMargin;
                                }
                                viewPropertyAnimatorAnimate.translationY(height + i).setInterpolator(new AccelerateInterpolator(3.0f)).setDuration(500L).start();
                                return;
                            }
                            if (numValueOf.intValue() != 2 || searchMixChallengeBottomBarNew.i || (view = searchMixChallengeBottomBarNew.f) == null || (view2 = searchMixChallengeBottomBarNew.g) == null) {
                                return;
                            }
                            final int iIntValue = (((ViewUtilsKt.LIZJ(view2).getFirst().intValue() + view2.getWidth()) - view.getWidth()) - ViewUtilsKt.LIZJ(view).getFirst().intValue()) + 100;
                            final int width = view.getWidth();
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, iIntValue);
                            ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(view.getWidth(), view2.getWidth());
                            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 265));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.setDuration(1000L);
                            animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfInt);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0Vcg
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationStart(animation);
                                    searchMixChallengeBottomBarNew.i = true;
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation, boolean z) {
                                    ViewPropertyAnimator viewPropertyAnimatorTranslationXBy;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationEnd(animation, z);
                                    view.setVisibility(8);
                                    view2.setVisibility(0);
                                    View view3 = view;
                                    int i2 = width;
                                    ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                                    if (layoutParams2 != null) {
                                        layoutParams2.width = i2;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                                        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view.animate();
                                        if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorTranslationXBy = viewPropertyAnimatorAnimate2.translationXBy(-iIntValue)) != null) {
                                            viewPropertyAnimatorTranslationXBy.start();
                                            return;
                                        }
                                        return;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                }
                            });
                            animatorSet.start();
                        }
                    }
                }
            }) { // from class: X.1HJN
                public final C1HJT LIZ;
                public int LIZIZ;
                public boolean LIZJ;

                @Override // X.C1HJV
                public final void LIZIZ() {
                }

                {
                    Intrinsics.checkNotNullParameter(mHideAndShowListener, "mHideAndShowListener");
                    this.LIZ = mHideAndShowListener;
                    this.LIZJ = true;
                }

                @Override // X.C1HJV
                public final void onScrolled(int i) {
                    int i2 = this.LIZIZ;
                    if (i2 > 500) {
                        if (this.LIZJ) {
                            this.LIZJ = false;
                            this.LIZ.hide();
                            this.LIZIZ = 0;
                        }
                    } else if (i2 < -500 && !this.LIZJ) {
                        this.LIZJ = true;
                        this.LIZ.show();
                        this.LIZIZ = 0;
                    }
                    if (this.LIZJ) {
                        if (i <= 0) {
                            return;
                        }
                    } else if (i >= 0) {
                        return;
                    }
                    this.LIZIZ += i;
                }
            });
        }
    }
}
