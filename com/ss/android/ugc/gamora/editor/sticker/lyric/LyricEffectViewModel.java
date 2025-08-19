package com.ss.android.ugc.gamora.editor.sticker.lyric;

import X.C0GDR;
import X.C0R63;
import X.C1AQG;
import X.C738370Sr2;
import X.C741300Svl;
import X.InterfaceC741310Svm;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.gamora.editor.sticker.lyric.LyricEffectViewModel;
import com.ss.android.ugc.gamora.editor.sticker.lyric.LyricRepository;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class LyricEffectViewModel extends ViewModel {
    public static final /* synthetic */ int n = 0;
    public final Function0<LyricRepository> a;
    public final MutableLiveData<LiveDataWrapper<List<Effect>>> b;
    public final MutableLiveData<LiveDataWrapper<List<Effect>>> c;
    public final MutableLiveData<Unit> d;
    public final MutableLiveData<Unit> e;
    public final HashMap<String, Effect> f;
    public final HashMap<String, Effect> g;
    public List<Effect> h;
    public List<Effect> i;
    public final Map<String, Effect> j;
    public final Lazy k;
    public final C741300Svl l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13860m;

    public final InterfaceC741310Svm bl1() {
        return (InterfaceC741310Svm) this.f13860m.getValue();
    }

    public final LyricRepository dl1() {
        return (LyricRepository) this.k.getValue();
    }

    public final void fl1(EffectChannelResponse effectChannelResponse) {
        List<Effect> allCategoryEffects = effectChannelResponse.getAllCategoryEffects();
        if (!allCategoryEffects.isEmpty()) {
            this.h = CollectionsKt___CollectionsKt.toMutableList((Collection) allCategoryEffects);
        }
    }

    public static String al1(String str) {
        if (str == null) {
            return "";
        }
        try {
            String string = JSONObjectProtectorUtils.getString(new JSONObject(str), "LinkLyricsStyle");
            Intrinsics.checkNotNull(string);
            return string;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.lyr.lyr7", "gexlinva", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public final void el1(EffectChannelResponse effectChannelResponse) {
        List<Effect> allCategoryEffects = effectChannelResponse.getAllCategoryEffects();
        if (!allCategoryEffects.isEmpty()) {
            this.i = CollectionsKt___CollectionsKt.toMutableList((Collection) allCategoryEffects);
            for (Effect effect : allCategoryEffects) {
                this.j.put(al1(effect.getExtra()), effect);
            }
            this.d.setValue(null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0Svl] */
    public LyricEffectViewModel(Function0<LyricRepository> repositoryCreator) {
        Intrinsics.checkNotNullParameter(repositoryCreator, "repositoryCreator");
        this.a = repositoryCreator;
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new HashMap<>();
        this.g = new HashMap<>();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new LinkedHashMap();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1020));
        this.l = new C1AQG() { // from class: X.0Svl
            @Override // X.C1AQG
            public final boolean LIZ() {
                return true;
            }

            @Override // X.C1AQG
            public final void LIZJ() {
            }

            @Override // X.C1AQG
            public final Effect LIZIZ(Queue<Effect> queue) {
                Intrinsics.checkNotNullParameter(queue, "queue");
                int size = this.LIZ.h.size();
                for (int i = 0; i < size; i++) {
                    Effect effect = this.LIZ.h.get(i);
                    C0GDR effectPlatform = this.LIZ.bl1().getEffectPlatform();
                    Intrinsics.checkNotNull(effectPlatform);
                    boolean zLJIJI = effectPlatform.LJIJI(effect);
                    boolean zContains = queue.contains(effect);
                    Effect effectCl1 = this.LIZ.cl1(effect);
                    C0GDR effectPlatform2 = this.LIZ.bl1().getEffectPlatform();
                    Intrinsics.checkNotNull(effectPlatform2);
                    boolean zLJIJI2 = effectPlatform2.LJIJI(effectCl1);
                    boolean zContains2 = queue.contains(effectCl1);
                    if (!zLJIJI && !zContains) {
                        return effect;
                    }
                    if (!zLJIJI2 && !zContains2) {
                        return effectCl1;
                    }
                    if (zLJIJI && zLJIJI2) {
                        this.LIZ.bl1().LIZ(effect, effect, false);
                    }
                }
                return null;
            }
        };
        this.f13860m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1019));
    }

    public final Effect cl1(Effect lyricEffect) {
        Intrinsics.checkNotNullParameter(lyricEffect, "lyricEffect");
        String strAl1 = al1(lyricEffect.getExtra());
        if (strAl1.length() == 0) {
            if (this.h.size() > 0) {
                this.h.size();
                String strAl12 = al1(this.h.get(0).getExtra());
                if (strAl12.length() == 0) {
                    return (Effect) CollectionsKt___CollectionsKt.getOrNull(this.i, 0);
                }
                return (Effect) ((LinkedHashMap) this.j).get(strAl12);
            }
            return null;
        }
        return (Effect) ((LinkedHashMap) this.j).get(strAl1);
    }

    public static final class Companion {
        @JvmStatic
        public static LyricEffectViewModel LIZ(FragmentActivity activity, LifecycleOwner lifecycleOwner, Scene scene) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(scene, "scene");
            final ALambdaS542S0200000_17 aLambdaS542S0200000_17 = new ALambdaS542S0200000_17(activity, lifecycleOwner, 119);
            return (LyricEffectViewModel) C0R63.LIZLLL(scene, activity, new ViewModelProvider.Factory(aLambdaS542S0200000_17) { // from class: X.0Su0
                public final Function0<LyricRepository> a;

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                {
                    Intrinsics.checkNotNullParameter(aLambdaS542S0200000_17, "repositoryCreator");
                    this.a = aLambdaS542S0200000_17;
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    if (modelClass.isAssignableFrom(LyricEffectViewModel.class)) {
                        return new LyricEffectViewModel(this.a);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknow ViewModel class: ");
                    sb.append(modelClass.getName());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }).get(LyricEffectViewModel.class);
        }
    }

    public final void Yk1(final Effect lyricEffect, final String fontId, final String titleEffectId, final ObservableEmitter<C738370Sr2> emitter) {
        Intrinsics.checkNotNullParameter(lyricEffect, "lyricEffect");
        Intrinsics.checkNotNullParameter(fontId, "fontId");
        Intrinsics.checkNotNullParameter(titleEffectId, "titleEffectId");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Effect effect = this.f.get(fontId);
        if (effect != null) {
            Zk1(lyricEffect, effect, titleEffectId, emitter);
            return;
        }
        C0GDR effectPlatform = bl1().getEffectPlatform();
        if (effectPlatform != null) {
            effectPlatform.LJIIJJI(fontId, null, new IFetchEffectListener() { // from class: X.0StX
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    Effect effect3 = effect2;
                    if (effect3 != null) {
                        LyricEffectViewModel lyricEffectViewModel = this;
                        String str = fontId;
                        Effect effect4 = lyricEffect;
                        String str2 = titleEffectId;
                        ObservableEmitter<C738370Sr2> observableEmitter = emitter;
                        lyricEffectViewModel.f.put(str, effect3);
                        lyricEffectViewModel.Zk1(effect4, effect3, str2, observableEmitter);
                        return;
                    }
                    emitter.tryOnError(new IllegalStateException("Download Ktv Lyric Font Failed."));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    emitter.tryOnError(new IllegalStateException("Download Ktv Lyric Font Failed."));
                }
            });
        } else {
            emitter.tryOnError(new IllegalStateException("Download Ktv Lyric Font Failed."));
        }
    }

    public final void Zk1(final Effect lyricEffect, final Effect fontEffect, final String titleEffectId, final ObservableEmitter<C738370Sr2> emitter) {
        Intrinsics.checkNotNullParameter(lyricEffect, "lyricEffect");
        Intrinsics.checkNotNullParameter(fontEffect, "fontEffect");
        Intrinsics.checkNotNullParameter(titleEffectId, "titleEffectId");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Effect effect = this.g.get(titleEffectId);
        if (effect != null) {
            emitter.onNext(new C738370Sr2(lyricEffect, fontEffect, effect));
            return;
        }
        C0GDR effectPlatform = bl1().getEffectPlatform();
        if (effectPlatform != null) {
            effectPlatform.LJIIJJI(titleEffectId, null, new IFetchEffectListener() { // from class: X.0StW
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    Effect effect3 = effect2;
                    if (effect3 != null) {
                        LyricEffectViewModel lyricEffectViewModel = this;
                        String str = titleEffectId;
                        ObservableEmitter<C738370Sr2> observableEmitter = emitter;
                        Effect effect4 = lyricEffect;
                        Effect effect5 = fontEffect;
                        lyricEffectViewModel.g.put(str, effect3);
                        observableEmitter.onNext(new C738370Sr2(effect4, effect5, effect3));
                        return;
                    }
                    emitter.tryOnError(new IllegalStateException("Download Ktv Lyric Title Failed."));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    emitter.tryOnError(new IllegalStateException("Download Ktv Lyric Title Failed."));
                }
            });
        } else {
            emitter.tryOnError(new IllegalStateException("Download Ktv Lyric Title Failed."));
        }
    }
}
