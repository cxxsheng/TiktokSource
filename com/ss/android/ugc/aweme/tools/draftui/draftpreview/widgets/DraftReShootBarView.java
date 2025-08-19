package com.ss.android.ugc.aweme.tools.draftui.draftpreview.widgets;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0GFS;
import X.C0GU1;
import X.C0R65;
import X.C0XNL;
import X.C1G59;
import X.C2268221DjV;
import X.C545340LKf;
import X.C701580RXd;
import X.C701690RXo;
import X.C702250RZs;
import X.C757990Tha;
import X.C765560Ttn;
import X.InterfaceC679930Qey;
import Y.AActionS582S0100000_18;
import Y.ACListenerS46S0100000_9;
import Y.AFunctionS451S0100000_18;
import Y.AOSubscribeS762S0100000_9;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.model.SimpleEffect;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMusicHelper;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.utils.CollectionUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class DraftReShootBarView extends LinearLayout {
    public AwemeDraft a;
    public C0GU1 b;
    public Disposable c;

    private final InterfaceC679930Qey getLoadingDialog() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS46S0100000_9(this, 49);
        creativeStyleProgressBuilder.LIZ.LIZJ = getResources().getString(R.string.__res_0x7f11854f);
        return CreativeStyleProgressFactory.LIZ(context, 1011, creativeStyleProgressBuilder);
    }

    public final Observable<Effect> LIZ() {
        Observable<Effect> observableOnErrorReturn = Observable.create(new AOSubscribeS762S0100000_9(this, 14)).onErrorReturn(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 430), 12));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
        return observableOnErrorReturn;
    }

    public final String LIZJ() {
        List listSplit$default;
        String str;
        String strLLFFF;
        AwemeDraft awemeDraft = this.a;
        if (awemeDraft != null && (strLLFFF = awemeDraft.LLFFF()) != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLLFFF, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        } else {
            listSplit$default = null;
        }
        if (CollectionUtil.isListEmpty(listSplit$default) || listSplit$default == null || (str = (String) CollectionsKt___CollectionsKt.last(listSplit$default)) == null) {
            return "";
        }
        return str;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.b = EffectPlatformExtension.LIZIZ(context, true, null);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mqo), "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1xi_res_0x7f0ab575), "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Thb
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                this.d.LIZIZ();
            }
        });
    }

    private final String getStickerName() {
        ArrayList arrayList;
        String str;
        String name;
        AwemeDraft awemeDraft = this.a;
        if (awemeDraft == null) {
            return "";
        }
        ArrayList<TimeSpeedModelExtension> arrayListLLIIZ = awemeDraft.LLIIZ();
        if (arrayListLLIIZ != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLLIIZ, 10));
            Iterator<TimeSpeedModelExtension> it = arrayListLLIIZ.iterator();
            while (it.hasNext()) {
                SimpleEffect effectInfo = it.next().getEffectInfo();
                if (effectInfo == null || (name = effectInfo.getName()) == null) {
                    name = "";
                }
                arrayList.add(name);
            }
        } else {
            arrayList = null;
        }
        if (CollectionUtil.isListEmpty(arrayList) || arrayList == null || (str = (String) CollectionsKt___CollectionsKt.last((List) arrayList)) == null) {
            return "";
        }
        return str;
    }

    public final void LIZIZ() {
        AVMusic aVMusicM967clone;
        AVMusic aVMusicLJJZ;
        AwemeDraft awemeDraft = this.a;
        if (awemeDraft != null && (aVMusicLJJZ = awemeDraft.LJJZ()) != null) {
            aVMusicM967clone = aVMusicLJJZ.m967clone();
            if (aVMusicM967clone != null) {
                aVMusicM967clone.setMusicPriority(99);
                aVMusicM967clone.musicType = 1;
                C701690RXo.LJ().LJI(aVMusicM967clone, false);
            }
        } else {
            aVMusicM967clone = null;
        }
        if (!((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().checkIsAlreadyPublished(getContext())) {
            return;
        }
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (aVMusicM967clone == null) {
            LIZ().subscribeOn(Schedulers.io()).doFinally(new AActionS582S0100000_18(getLoadingDialog(), 4)).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Effect>() { // from class: X.0ThY
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.c = d;
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Disposable disposable;
                    Intrinsics.checkNotNullParameter(e, "e");
                    Disposable disposable2 = this.a.c;
                    if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a.c) != null) {
                        disposable.dispose();
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(Effect effect) {
                    int iLJJZZIII;
                    Disposable disposable;
                    Effect it = effect;
                    Intrinsics.checkNotNullParameter(it, "it");
                    AwemeDraft awemeDraft2 = this.a.a;
                    if (awemeDraft2 != null) {
                        iLJJZZIII = awemeDraft2.LJJZZIII();
                    } else {
                        iLJJZZIII = 0;
                    }
                    this.a.LIZLLL(context, new C757990Tha(new C545340LKf(null, "", "", null), it), iLJJZZIII);
                    Disposable disposable2 = this.a.c;
                    if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a.c) != null) {
                        disposable.dispose();
                    }
                }
            });
        } else {
            InterfaceC679930Qey loadingDialog = getLoadingDialog();
            Observable.zip(DraftMusicHelper.LIZ(context, aVMusicM967clone, loadingDialog), LIZ(), new BiFunction() { // from class: X.0Thd
                @Override // io.reactivex.functions.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    C545340LKf t2 = (C545340LKf) obj;
                    Effect u = (Effect) obj2;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    Intrinsics.checkNotNullParameter(u, "u");
                    return new C757990Tha(t2, u);
                }
            }).subscribeOn(Schedulers.io()).doFinally(new AActionS582S0100000_18(loadingDialog, 3)).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C757990Tha>() { // from class: X.0ThZ
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.c = d;
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Disposable disposable;
                    Intrinsics.checkNotNullParameter(e, "e");
                    Disposable disposable2 = this.a.c;
                    if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a.c) != null) {
                        disposable.dispose();
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(C757990Tha c757990Tha) {
                    int iLJJZZIII;
                    Disposable disposable;
                    C757990Tha it = c757990Tha;
                    Intrinsics.checkNotNullParameter(it, "it");
                    AwemeDraft awemeDraft2 = this.a.a;
                    if (awemeDraft2 != null) {
                        iLJJZZIII = awemeDraft2.LJJZZIII();
                    } else {
                        iLJJZZIII = 0;
                    }
                    this.a.LIZLLL(context, it, iLJJZZIII);
                    Disposable disposable2 = this.a.c;
                    if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a.c) != null) {
                        disposable.dispose();
                    }
                }
            });
        }
    }

    public final Effect getEmptyEffect() {
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect.setId("error");
        return effect;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra49.wid.DraftReShootBarView", "com_ss_android_ugc_aweme_tools_draftui_draftpreview_widgets_DraftReShootBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftReShootBarView(Context context, AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(Context context, C757990Tha c757990Tha, int i) {
        AVMusicWaveBean aVMusicWaveBean;
        String str;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        CreativeMonitorExperiment.LJII("shoot", new ALambdaS137S1100000_12(string, c757990Tha, 95));
        C0GFS c0gfs = C0GFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toVideoActivity() called with: context = [ ], path = [ ");
        sb.append(c757990Tha.LIZ.LIZJ);
        sb.append("], musicStart = [");
        sb.append(i);
        sb.append(']');
        C1G59.LIZJ(c0gfs, StringBuilderCache.release(sb));
        Intent intent = new Intent();
        C545340LKf c545340LKf = c757990Tha.LIZ;
        if (c545340LKf != null && (str = c545340LKf.LIZJ) != null) {
            intent.putExtra(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        }
        intent.putExtra("music_start", i);
        boolean z = true;
        intent.putExtra("record_from", 1);
        intent.putExtra("translation_type", 3);
        intent.putExtra("shoot_way", "draft_again");
        intent.putExtra("creation_id", string);
        Effect effect = c757990Tha.LIZIZ;
        if (effect != null && !Intrinsics.areEqual("error", effect.getId())) {
            intent.putExtra("first_sticker", (Parcelable) effect);
            String strLIZJ = LIZJ();
            ArrayList arrayList = new ArrayList();
            arrayList.add(strLIZJ);
            intent.putExtra("reuse_sticker_ids", arrayList);
        }
        C702250RZs.LIZ(intent, "draft_again");
        C545340LKf c545340LKf2 = c757990Tha.LIZ;
        if (c545340LKf2 != null && (aVMusicWaveBean = c545340LKf2.LIZ) != null) {
            intent.putExtra("music_wave_data", aVMusicWaveBean);
        }
        C701580RXd.LIZ = null;
        C701690RXo.LJ().LIZLLL = null;
        C701690RXo.LJ().LJFF = null;
        intent.setClass(context, C2268221DjV.LIZ().LJIILLIIL().getVideoRecordActivityClass());
        Lazy lazy = SCreationConfig.LIZ;
        if (!SCreationConfig.LJIIIZ() || !(context instanceof C0R65) || !((C0R65) context).LJJJJZI()) {
            z = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
        if (singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            C765560Ttn.LIZJ(context, intent.getExtras(), null, null);
            callResult.setValue(Unit.INSTANCE);
        }
        if (!singleCreativeCallScope.getEnable()) {
            CallResult callResult2 = singleCreativeCallScope.getCallResult();
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            callResult2.setValue(Unit.INSTANCE);
        }
        if (singleCreativeCallScope.getCallResult().getValue() != null) {
            return;
        }
        "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
    }
}
