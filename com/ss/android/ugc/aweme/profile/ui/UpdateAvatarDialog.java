package com.ss.android.ugc.aweme.profile.ui;

import X.C05P3;
import X.C0W3D;
import X.C0XWL;
import X.C1069280dp5;
import X.C19427610sp;
import X.C1CAN;
import X.C1CN7;
import X.C1CN9;
import X.C2201181Ayf;
import X.C536530KuG;
import X.C817760Vvn;
import X.C819550Vyg;
import X.C819580Vyj;
import X.InterfaceC2201171Aye;
import X.InterfaceC2201201Ayh;
import X.InterfaceC539680KzL;
import Y.ACListenerS57S0100000_20;
import Y.ACListenerS82S0100000_46;
import Y.AConsumerS133S0100000_46;
import Y.AConsumerS195S0000000_46;
import Y.AOSubscribeS379S0200000_46;
import Y.AOSubscribeS782S0100000_46;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS36S0110000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.ui.UpdateAvatarDialog;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class UpdateAvatarDialog extends UpdateUserInfoDialog implements InterfaceC539680KzL, InterfaceC2201171Aye {
    public boolean isAvatarSelected;
    public ImageView ivDisclaimer;
    public Activity mActivity;
    public C2201181Ayf mAdapter;
    public View mAvatarContainer;
    public ImageView mAvatarDecoration;
    public AvatarImageView mAvatarImageView;
    public InterfaceC2201201Ayh mAvatarPresenter;
    public List<Integer> mDecorationList;
    public RecyclerView mDecorationRecyclerView;
    public Disposable mDisposable;
    public Fragment mFragment;
    public boolean mIsDecorationAdded;
    public int mLastSelectIndex;
    public TextView mPolicyDes;
    public int mUpdateType;
    public ViewGroup mVpExpandContainer;
    public TextView txtDisclaimer;
    public static final int[] DECORATION_LIST = {R.drawable.__res_0x7f08513a, R.drawable.__res_0x7f08513b, R.drawable.__res_0x7f08513c, R.drawable.__res_0x7f08513d};
    public static final int[] SHOW_DECORATION_LIST = {R.drawable.__res_0x7f085135, R.drawable.__res_0x7f085136, R.drawable.__res_0x7f085137, R.drawable.__res_0x7f085138};
    public static final String[] MERGE_DECORATION_LIST = {"profile_pic_pop_profile_select_no_bg_1.png", "profile_pic_pop_profile_select_no_bg_2.png", "profile_pic_pop_profile_select_no_bg_3.png", "profile_pic_pop_profile_select_no_bg_4.png"};

    @Override // X.InterfaceC539680KzL
    public void onAvatarUploadFailed(Exception exc) {
    }

    public void onChooseAvatarFailed() {
    }

    private int getDecorationIndex() {
        int i = this.mLastSelectIndex;
        if (i < 0 || i >= MERGE_DECORATION_LIST.length) {
            return 0;
        }
        return i;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.UpdateUserInfoDialog
    public int getDialogLayout() {
        if (this.mUpdateType == 3) {
            return R.layout.__res_0x7f0d2a71;
        }
        return R.layout.__res_0x7f0d2a6f;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.mDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private void initAvatarView() {
        FrescoHelper.LJIIJJI(C0W3D.LIZIZ(this.mUser), this.mAvatarImageView);
        View view = this.mAvatarContainer;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS82S0100000_46(this, 42));
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.UpdateUserInfoDialog
    public void initData() {
        super.initData();
        for (int i : DECORATION_LIST) {
            this.mDecorationList.add(Integer.valueOf(i));
        }
    }

    private void initDecorationList() {
        C2201181Ayf c2201181Ayf = new C2201181Ayf();
        this.mAdapter = c2201181Ayf;
        c2201181Ayf.setShowFooter(false);
        this.mAdapter.z = this;
        this.mDecorationRecyclerView.setNestedScrollingEnabled(false);
        this.mDecorationRecyclerView.setAdapter(this.mAdapter);
        this.mDecorationRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BLt
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int iDip2Px;
                int iDip2Px2;
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    iDip2Px = 0;
                } else {
                    iDip2Px = (int) UIUtils.dip2Px(view.getContext(), 4.0f);
                }
                if (recyclerView.getLayoutManager() != null && childAdapterPosition != r0.getItemCount() - 1) {
                    iDip2Px2 = (int) UIUtils.dip2Px(view.getContext(), 4.0f);
                } else {
                    iDip2Px2 = 0;
                }
                rect.set(iDip2Px, 0, iDip2Px2, 0);
            }
        });
        final Context context = getContext();
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(context) { // from class: X.1Ayd
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }
        };
        wrapLinearLayoutManager.setOrientation(0);
        this.mDecorationRecyclerView.setLayoutManager(wrapLinearLayoutManager);
        this.mAdapter.setData(this.mDecorationList);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.UpdateUserInfoDialog
    public void updateUserInfo() {
        String string;
        if (this.mUpdateType == 3) {
            EditText editText = this.mNickNameEditText;
            if (editText != null && editText.getText() != null) {
                string = this.mNickNameEditText.getText().toString();
            } else {
                string = "";
            }
            if (isInValidNickName(string)) {
                return;
            }
        }
        if (this.isAvatarSelected) {
            if (!this.mIsDecorationAdded) {
                InterfaceC2201201Ayh interfaceC2201201Ayh = this.mAvatarPresenter;
                if (interfaceC2201201Ayh != null) {
                    interfaceC2201201Ayh.uploadAvatar(C536530KuG.LIZJ().getAbsolutePath(), null);
                    return;
                }
                return;
            }
            this.mDisposable = Observable.zip(Observable.create(new ObservableOnSubscribe() { // from class: X.1Aya
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter observableEmitter) {
                    UpdateAvatarDialog.lambda$updateUserInfo$0(observableEmitter);
                }
            }).subscribeOn(Schedulers.io()), Observable.create(new AOSubscribeS782S0100000_46(this, 5)).subscribeOn(Schedulers.io()), new BiFunction() { // from class: X.1Ayc
                @Override // io.reactivex.functions.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return this.LIZ.lambda$updateUserInfo$2(obj, obj2);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(this, 118), new AConsumerS195S0000000_46(1));
        } else {
            FrescoHelper.loadBitmapSynchronized(C0W3D.LIZIZ(this.mUser), 0, 0, new ConsumerC() { // from class: X.1Ayb
                @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                public final void accept(Object obj) {
                    this.LIZ.lambda$updateUserInfo$8((Bitmap) obj);
                }
            });
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", C819550Vyg.LIZ(this.mUpdateType));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_update_alert_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.UpdateAvatarDialog", "com.ss.android.ugc.aweme.profile.ui.UpdateAvatarDialog", "updateUserInfo", "()V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.ui.UpdateUserInfoDialog
    public void initView() {
        int i;
        int i2;
        String strReplaceAll;
        String string;
        int i3;
        super.initView();
        String policyContent = getPolicyContent();
        final TextView textView = this.mPolicyDes;
        final ViewGroup viewGroup = this.mVpExpandContainer;
        final TextView textView2 = this.txtDisclaimer;
        final ImageView imageView = this.ivDisclaimer;
        if (!TextUtils.isEmpty(policyContent)) {
            if (C1069280dp5.LIZ(textView.getContext())) {
                i = -1;
            } else {
                i = -2;
            }
            boolean zBaseIsLeftToRight = new Bidi(policyContent, i).baseIsLeftToRight();
            boolean zLIZ = C1069280dp5.LIZ(viewGroup.getContext());
            View view = (View) textView.getParent();
            boolean z = !zBaseIsLeftToRight;
            ViewCompat.setLayoutDirection(view, z ? 1 : 0);
            int i4 = 3;
            if (zBaseIsLeftToRight) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            textView.setGravity(i2);
            if (!zBaseIsLeftToRight) {
                i4 = 2;
            }
            textView.setTextDirection(i4);
            viewGroup.setLayoutDirection(zLIZ ? 1 : 0);
            C1CN7 c1cn7 = C1CN9.LIZLLL;
            String strLIZLLL = new C1CAN(z).LIZ().LIZLLL(policyContent);
            if (zBaseIsLeftToRight) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 8237);
                sb.append(strLIZLLL);
                sb.append((char) 8237);
                strReplaceAll = StringBuilderCache.release(sb);
            } else {
                strReplaceAll = strLIZLLL.replaceAll("(?<!^)(#)([a-zA-Z0-9])", "\u200e$1\u200e$2");
            }
            if (!TextUtils.equals(textView.getText(), strReplaceAll)) {
                int i5 = 0;
                if (!TextUtils.isEmpty(textView.getText())) {
                    imageView.setSelected(false);
                    if (textView2 != null) {
                        textView2.setText(C817760Vvn.LJFF(R.string.__res_0x7f112c77));
                    }
                    imageView.setRotation(0.0f);
                    textView.getLayoutParams().height = -2;
                    int dimension = (int) imageView.getResources().getDimension(R.dimen.__res_0x7f07095f);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
                    marginLayoutParams.topMargin = dimension;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
                }
                int iDip2Px = (int) UIUtils.dip2Px(textView.getContext(), 240.0f);
                final SpannableString spannableString = new SpannableString(strReplaceAll);
                if (textView2 != null && textView2.getText() != null) {
                    string = textView2.getText().toString();
                } else {
                    string = "";
                }
                C0XWL c0xwl = new C0XWL(textView.getPaint(), iDip2Px, string);
                final SpannableString spannableStringLIZ = c0xwl.LIZ(spannableString);
                textView.setText(spannableStringLIZ);
                if (c0xwl.LJ) {
                    final DynamicLayout dynamicLayout = new DynamicLayout(spannableString.toString(), textView.getPaint(), iDip2Px, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
                    final int height = dynamicLayout.getHeight();
                    if (!TextUtils.isEmpty(strReplaceAll)) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    textView2.setVisibility(i3);
                    if (TextUtils.isEmpty(strReplaceAll)) {
                        i5 = 8;
                    }
                    imageView.setVisibility(i5);
                    TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0XWZ
                        @Override // java.lang.Runnable
                        public final void run() {
                            final TextView textView3 = textView;
                            int i6 = height;
                            DynamicLayout dynamicLayout2 = dynamicLayout;
                            SpannableString spannableString2 = spannableString;
                            final ImageView imageView2 = imageView;
                            TextView textView4 = textView2;
                            final ViewGroup viewGroup2 = viewGroup;
                            final boolean z2 = false;
                            final SpannableString spannableString3 = spannableStringLIZ;
                            final int height2 = textView3.getHeight();
                            final int lineCount = (int) (i6 + (dynamicLayout2.getLineCount() * UIUtils.dip2Px(textView3.getContext(), 2.0f)));
                            if (height2 == lineCount) {
                                textView3.setText(spannableString2);
                                return;
                            }
                            imageView2.setSelected(true);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS57S0100000_20(imageView2, 148));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new View.OnClickListener() { // from class: X.0Vs4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) throws Resources.NotFoundException {
                                    float dimension2;
                                    float fDip2Px;
                                    int i7;
                                    ValueAnimator valueAnimatorOfInt;
                                    ValueAnimator valueAnimatorOfInt2;
                                    ImageView imageView3 = imageView2;
                                    ViewGroup viewGroup3 = viewGroup2;
                                    final TextView textView5 = textView3;
                                    int i8 = lineCount;
                                    int i9 = height2;
                                    boolean z3 = z2;
                                    final SpannableString spannableString4 = spannableString3;
                                    final boolean zIsSelected = imageView3.isSelected();
                                    AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.03vN
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animator) {
                                            super.onAnimationEnd(animator);
                                            TextView textView6 = textView5;
                                            if (textView6 == null) {
                                                return;
                                            }
                                            if (!zIsSelected) {
                                                textView6.setText(spannableString4);
                                            }
                                            ViewGroup.LayoutParams layoutParams = textView5.getLayoutParams();
                                            if (layoutParams == null) {
                                                return;
                                            }
                                            layoutParams.height = -2;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView5, layoutParams);
                                        }
                                    };
                                    if (z3) {
                                        dimension2 = UIUtils.dip2Px(imageView3.getContext(), 20.0f);
                                    } else {
                                        dimension2 = imageView3.getResources().getDimension(R.dimen.__res_0x7f07095c);
                                    }
                                    int i10 = (int) dimension2;
                                    if (z3) {
                                        fDip2Px = UIUtils.dip2Px(imageView3.getContext(), 12.0f);
                                    } else {
                                        fDip2Px = UIUtils.dip2Px(imageView3.getContext(), 0.0f);
                                    }
                                    int i11 = (int) fDip2Px;
                                    int i12 = -180;
                                    if (zIsSelected) {
                                        i7 = 0;
                                    } else {
                                        i7 = -180;
                                        i12 = 0;
                                    }
                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView3, "rotation", i7, i12);
                                    if (zIsSelected) {
                                        valueAnimatorOfInt = ValueAnimator.ofInt(i10, i11);
                                        valueAnimatorOfInt2 = ValueAnimator.ofInt(i9, i8);
                                    } else {
                                        valueAnimatorOfInt = ValueAnimator.ofInt(i11, i10);
                                        valueAnimatorOfInt2 = ValueAnimator.ofInt(i8, i9);
                                    }
                                    valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                                    valueAnimatorOfInt.addUpdateListener(new AUListenerS36S0110000_1(viewGroup3, z3, 2));
                                    valueAnimatorOfInt2.addUpdateListener(new AUListenerS189S0100000_1(textView5, 220));
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.play(objectAnimatorOfFloat).with(valueAnimatorOfInt).with(valueAnimatorOfInt2);
                                    TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListenerAdapter);
                                    animatorSet.setDuration(400L);
                                    animatorSet.start();
                                    if (zIsSelected) {
                                        if (C1210950hVa.LIZIZ == null) {
                                            C1210950hVa.LIZIZ = new C1210950hVa();
                                        }
                                        textView5.setMovementMethod(C1210950hVa.LIZIZ);
                                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                                        String string2 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f117a55);
                                        String cache = SharePrefCache.inst().getUpdateUserTipContent().getCache();
                                        if (TextUtils.isEmpty(cache)) {
                                            cache = appContextManager.getApplicationContext().getString(R.string.__res_0x7f1122ed);
                                        }
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(cache);
                                        sb2.append(string2);
                                        String strRelease = StringBuilderCache.release(sb2);
                                        int iIndexOf = strRelease.indexOf(string2);
                                        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(strRelease);
                                        final int iLIZIZ = C817760Vvn.LIZIZ(R.color.__res_0x7f060156);
                                        final int iLIZIZ2 = C817760Vvn.LIZIZ(R.color.__res_0x7f0601cc);
                                        spannableNewSpannable.setSpan(new AbstractC815470Vs6(iLIZIZ, iLIZIZ2) { // from class: X.0Vs5
                                            @Override // android.text.style.ClickableSpan
                                            public final void onClick(View view3) {
                                                C2249061Cth.LIZLLL();
                                                C2249061Cth.LJFF.LJIIIZ(SharePrefCache.inst().getJudgementClauseScheme().getCache());
                                            }
                                        }, iIndexOf, string2.length() + iIndexOf, 17);
                                        textView5.setText(spannableNewSpannable);
                                        viewGroup3.setVisibility(8);
                                    }
                                }
                            });
                        }
                    });
                } else {
                    imageView.setVisibility(8);
                    textView2.setVisibility(8);
                }
            }
        }
        initAvatarView();
        initDecorationList();
    }

    public void setFragment(Fragment fragment) {
        this.mFragment = fragment;
    }

    public static void lambda$updateUserInfo$4(Throwable th) {
        if (th != null) {
            th.toString();
            Lazy lazy = PandaLog.LIZ;
        }
    }

    public static void lambda$updateUserInfo$7(Throwable th) {
        if (th != null) {
            th.toString();
            Lazy lazy = PandaLog.LIZ;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAvatarView$9(View view) {
        InterfaceC2201201Ayh interfaceC2201201Ayh = this.mAvatarPresenter;
        if (interfaceC2201201Ayh != null) {
            interfaceC2201201Ayh.onClickUploadAvatarImage(0);
        }
    }

    public static /* synthetic */ void lambda$updateUserInfo$0(ObservableEmitter observableEmitter) {
        observableEmitter.onNext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(C536530KuG.LIZJ().getAbsolutePath()));
    }

    public void initPresenter(InterfaceC2201201Ayh interfaceC2201201Ayh) {
        this.mAvatarPresenter = interfaceC2201201Ayh;
        interfaceC2201201Ayh.bindView(this);
        this.mAvatarPresenter.initHeadUploadHelper(this.mActivity, this.mFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateUserInfo$1(final ObservableEmitter observableEmitter) {
        C19427610sp.LIZLLL(MERGE_DECORATION_LIST[getDecorationIndex()], new DummyImageLoadListener() { // from class: X.0Jdq
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                observableEmitter.onNext(bitmap);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                observableEmitter.onError(th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateUserInfo$3(Object obj) {
        if (obj instanceof String) {
            String str = (String) obj;
            if (this.mAvatarPresenter != null && !TextUtils.isEmpty(str)) {
                this.mAvatarPresenter.uploadAvatar(str, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateUserInfo$6(Object obj) {
        if (obj instanceof String) {
            String str = (String) obj;
            if (this.mAvatarPresenter != null && !TextUtils.isEmpty(str)) {
                this.mAvatarPresenter.uploadAvatar(str, null);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(i);
        new UpdateAvatarDialog_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateUserInfo$8(Bitmap bitmap) {
        this.mDisposable = Observable.create(new AOSubscribeS379S0200000_46(bitmap, this, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(this, 117), new AConsumerS195S0000000_46(0));
    }

    @Override // X.InterfaceC2201171Aye
    public void onItemClicker(int i) {
        boolean z;
        this.mIsDecorationAdded = true;
        if (this.isAvatarSelected) {
            if (this.mLastSelectIndex != i) {
                z = true;
            } else {
                z = false;
            }
            this.mIsDecorationAdded = z;
        }
        ImageView imageView = this.mAvatarDecoration;
        if (imageView != null) {
            if (this.mIsDecorationAdded) {
                ViewUtils.LJIILL(true, imageView);
                this.mAvatarDecoration.setImageResource(SHOW_DECORATION_LIST[i]);
                this.mLastSelectIndex = i;
            } else {
                ViewUtils.LJIILL(false, imageView);
                this.mLastSelectIndex = -1;
            }
        }
    }

    @Override // X.InterfaceC539680KzL
    public void onAvatarUploadSuccess(AvatarUri avatarUri) {
        InterfaceC2201201Ayh interfaceC2201201Ayh = this.mAvatarPresenter;
        if (interfaceC2201201Ayh != null) {
            interfaceC2201201Ayh.dismissProgressDialog();
        }
        if (avatarUri == null) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1101c1).show();
            return;
        }
        C819580Vyj c819580Vyj = this.mUpdateUserInfo;
        if (c819580Vyj != null && this.mUserPresenter != null) {
            c819580Vyj.LIZIZ(avatarUri);
            if (this.mUpdateType == 3) {
                String string = this.mNickNameEditText.getText().toString();
                if (!C05P3.LIZ(string)) {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1162ea).show();
                    return;
                } else if (!TextUtils.equals(string, AccountProxyService.userService().getCurUser().getNickname())) {
                    this.mUpdateUserInfo.LIZ = string;
                }
            }
            Map<String, String> mapLIZ = this.mUpdateUserInfo.LIZ();
            ((HashMap) mapLIZ).put("target_user", ProfileManager.VERSION);
            this.mUserPresenter.updateUserInfo(mapLIZ);
        }
    }

    @Override // X.InterfaceC539680KzL
    public void onChooseAvatarSuccess(String str) {
        this.isAvatarSelected = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Fresco.getImagePipeline().evictFromCache(uri);
        FrescoHelper.bindImage((RemoteImageView) this.mAvatarImageView, uri.toString());
        ImageView imageView = this.mAvatarDecoration;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        C2201181Ayf c2201181Ayf = this.mAdapter;
        if (c2201181Ayf != null) {
            c2201181Ayf.x = true;
            ((HashMap) c2201181Ayf.A).clear();
            C2201181Ayf c2201181Ayf2 = this.mAdapter;
            c2201181Ayf2.y = -1;
            c2201181Ayf2.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$updateUserInfo$2(Object obj, Object obj2) {
        if ((obj instanceof Bitmap) && (obj2 instanceof Bitmap)) {
            return mergeDecoration((Bitmap) obj, (Bitmap) obj2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateUserInfo$5(final Bitmap bitmap, final ObservableEmitter observableEmitter) {
        C19427610sp.LIZLLL(MERGE_DECORATION_LIST[getDecorationIndex()], new DummyImageLoadListener() { // from class: X.1AcU
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                observableEmitter.onError(th);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap2) {
                Bitmap bitmap3;
                if (bitmap2 != null && (bitmap3 = bitmap) != null) {
                    observableEmitter.onNext(this.c.mergeDecoration(bitmap3, bitmap2));
                }
            }
        });
    }

    public String mergeDecoration(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap);
        int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
        int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getConfig());
        if (bitmap2.getWidth() <= 0 || bitmap2.getHeight() <= 0) {
            return "";
        }
        Matrix matrix = new Matrix();
        matrix.postScale(width / bitmap2.getWidth(), height / bitmap2.getHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), bitmap2.getHeight(), matrix, true);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3, 0.0f, 0.0f, (Paint) null);
        File fileLIZJ = C536530KuG.LIZJ();
        boolean zSaveBitmapToSD = BitmapUtils.saveBitmapToSD(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, fileLIZJ.getParent(), fileLIZJ.getName());
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 != null) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.recycle();
        }
        bitmap2.recycle();
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3 != null) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3.recycle();
        }
        if (!zSaveBitmapToSD) {
            return "";
        }
        return fileLIZJ.getAbsolutePath();
    }

    public UpdateAvatarDialog(Context context, int i, InterfaceC2201201Ayh interfaceC2201201Ayh, Fragment fragment, boolean z) {
        super(context, z);
        this.mDecorationList = new ArrayList();
        this.mLastSelectIndex = -1;
        this.mActivity = (Activity) context;
        this.mUpdateType = i;
        this.mFragment = fragment;
        initPresenter(interfaceC2201201Ayh);
    }
}
