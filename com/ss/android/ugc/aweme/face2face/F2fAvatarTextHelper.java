package com.ss.android.ugc.aweme.face2face;

import X.C0QX5;
import X.C0QX6;
import X.C2044607sv;
import X.C2334008yV;
import X.C679360Qe3;
import Y.AConsumerS103S0100000_16;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.face2face.F2fAvatarTextHelper;
import com.ss.android.ugc.aweme.face2face.event.Face2FaceAdvertisementActivityInfo;
import com.ss.android.ugc.aweme.face2face.experiment.Face2FaceShakeAddFriendWidgetDesc;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class F2fAvatarTextHelper implements ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final TextView b;
    public final LifecycleOwner c;
    public ObjectAnimator d;
    public ObjectAnimator e;
    public final C0QX5 f;
    public int g;
    public Disposable h;
    public String i;
    public final List<String> j;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.e;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllListeners();
        }
        this.c.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = null;
        this.g = 0;
        this.b.setAlpha(1.0f);
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.d;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = null;
        this.h = Observable.interval(0L, (long) this.f.LIZ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 257), 9));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        MutableLiveData<List<String>> mutableLiveData;
        FragmentActivity activity = this.a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C2044607sv c2044607sv = (C2044607sv) ViewModelProviders.of(activity).get(C2044607sv.class);
        if (c2044607sv != null && (mutableLiveData = c2044607sv.a) != null) {
            mutableLiveData.observe(this.c, new C2334008yV(new ALambdaS900S0100000_16(this, 256)));
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.b, "alpha", 1.0f, 0.0f);
        this.d = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(250L);
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.b, "alpha", 0.0f, 1.0f);
        this.e = objectAnimatorOfFloat2;
        if (objectAnimatorOfFloat2 != null) {
            objectAnimatorOfFloat2.setDuration(250L);
        }
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimator, new Animator.AnimatorListener() { // from class: X.0Qe2
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    F2fAvatarTextHelper f2fAvatarTextHelper = this.a;
                    TextView textView = f2fAvatarTextHelper.b;
                    String string = (String) CollectionsKt___CollectionsKt.getOrNull(f2fAvatarTextHelper.j, f2fAvatarTextHelper.g);
                    String str = "";
                    if (string == null) {
                        string = "";
                    }
                    if (string.length() == 0 && f2fAvatarTextHelper.g != 0) {
                        String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) f2fAvatarTextHelper.j);
                        if (str2 != null) {
                            str = str2;
                        }
                        string = str;
                    }
                    if (string.length() == 0) {
                        string = f2fAvatarTextHelper.a.getResources().getString(R.string.__res_0x7f112c9a);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    textView.setText(string);
                    ObjectAnimator objectAnimator2 = this.a.e;
                    if (objectAnimator2 != null) {
                        objectAnimator2.setStartDelay(50L);
                    }
                    ObjectAnimator objectAnimator3 = this.a.e;
                    if (objectAnimator3 != null) {
                        objectAnimator3.start();
                    }
                }
            });
        }
    }

    public final void LIZ() {
        String strLJJLIIIJLLLLLLLZ;
        List<String> listListOf;
        List<String> listLIZIZ;
        String strLJJLIIIJLLLLLLLZ2;
        if (!NetworkStateManager.getInstance().LIZ()) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.a.getResources().getString(R.string.__res_0x7f112ca6));
        } else {
            Face2FaceAdvertisementActivityInfo face2FaceAdvertisementActivityInfo = C679360Qe3.LIZ;
            if (face2FaceAdvertisementActivityInfo != null) {
                strLJJLIIIJLLLLLLLZ = face2FaceAdvertisementActivityInfo.LJJLIIIJLLLLLLLZ();
            } else {
                strLJJLIIIJLLLLLLLZ = null;
            }
            if (!TextUtils.isEmpty(strLJJLIIIJLLLLLLLZ)) {
                Face2FaceAdvertisementActivityInfo face2FaceAdvertisementActivityInfo2 = C679360Qe3.LIZ;
                if (face2FaceAdvertisementActivityInfo2 == null || (strLJJLIIIJLLLLLLLZ2 = face2FaceAdvertisementActivityInfo2.LJJLIIIJLLLLLLLZ()) == null) {
                    strLJJLIIIJLLLLLLLZ2 = "";
                }
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(strLJJLIIIJLLLLLLLZ2);
            } else if (this.i.length() > 0) {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.i);
            } else if (Face2FaceShakeAddFriendWidgetDesc.LIZJ && (listLIZIZ = this.f.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
                listListOf = this.f.LIZIZ();
                if (listListOf == null) {
                    listListOf = CollectionsKt__CollectionsKt.emptyList();
                }
            } else {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.a.getResources().getString(R.string.__res_0x7f112c9a));
            }
        }
        ((ArrayList) this.j).clear();
        ((ArrayList) this.j).addAll(listListOf);
        if (listListOf.size() <= 1) {
            this.g = 0;
            this.b.setAlpha(1.0f);
            ObjectAnimator objectAnimator = this.e;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimator2 = this.d;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
        }
        if (!listListOf.isEmpty()) {
            this.b.setText((CharSequence) CollectionsKt___CollectionsKt.first((List) listListOf));
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.F2fAvatarTextHelper$1", f = "F2fAvatarTextHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.face2face.F2fAvatarTextHelper$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return F2fAvatarTextHelper.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                F2fAvatarTextHelper.this.c.getLifecycle().addObserver(F2fAvatarTextHelper.this);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public F2fAvatarTextHelper(FragmentActivity activity, TextView avatarView, FragmentActivity lifecycleOwner) {
        C0QX5 c0qx5;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(avatarView, "avatarView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = activity;
        this.b = avatarView;
        this.c = lifecycleOwner;
        C0QX5 c0qx52 = C0QX6.LIZ;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            c0qx5 = C0QX6.LIZ;
            C0QX5 c0qx53 = (C0QX5) settingsManager.getValueSafely("f2f_inner_intro", C0QX5.class, c0qx5);
            if (c0qx53 != null) {
                c0qx5 = c0qx53;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.set.fac9", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            c0qx5 = C0QX6.LIZ;
        }
        this.f = c0qx5;
        this.i = "";
        this.j = new ArrayList();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
    }
}
