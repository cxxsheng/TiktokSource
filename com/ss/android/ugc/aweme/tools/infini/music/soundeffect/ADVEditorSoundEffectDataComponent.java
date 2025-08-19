package com.ss.android.ugc.aweme.tools.infini.music.soundeffect;

import X.C1DUQ;
import X.C2259771DQe;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import Y.AActionS574S0100000_8;
import Y.AConsumerS96S0100000_8;
import bytekn.foundation.logger.Log;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportSoundEffect;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.network.MusicApiService;
import com.ss.android.ugc.aweme.music.network.bean.MusicList;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ADVEditorSoundEffectDataComponent extends LogicComponent<C1DUQ> implements C1DUQ, InterfaceC1882870yzK, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final int b;
    public final String c;
    public SoftReference<Map<String, ArrayList<MusicBuzModel>>> d;
    public final Map<String, Integer> e;
    public String f;
    public final Map<String, Boolean> g;
    public final Lazy h;
    public final Map<String, Integer> i;
    public final String j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // X.C1DUQ
    public final String vc0() {
        return this.f;
    }

    @Override // X.C1DUQ
    public final SoundEffectPlayHelper nX0() {
        return (SoundEffectPlayHelper) this.h.getValue();
    }

    @Override // X.C1DUQ
    public final void I10(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    @Override // X.C1DUQ
    public final int cn(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Integer num = (Integer) ((LinkedHashMap) this.i).get(tabId);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.C1DUQ
    public final boolean g81(String mcId) {
        Intrinsics.checkNotNullParameter(mcId, "mcId");
        return !Intrinsics.areEqual(((LinkedHashMap) this.g).get(mcId), Boolean.FALSE);
    }

    @Override // X.C1DUQ
    public final void preload(String mcId) {
        Intrinsics.checkNotNullParameter(mcId, "mcId");
        h10(mcId, true, true).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe();
    }

    @Override // X.C1DUQ
    public final Observable<ArrayList<MusicBuzModel>> cj(String mcId) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(mcId, "mcId");
        Integer num = (Integer) ((LinkedHashMap) this.e).get(mcId);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Observable<ArrayList<MusicBuzModel>> observableObserveOn = u0(this, mcId, iIntValue, false, 12).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public ADVEditorSoundEffectDataComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = 20;
        this.c = "ADVEditorSoundEffectDataComponent";
        this.d = new SoftReference<>(new LinkedHashMap());
        this.e = new LinkedHashMap();
        this.f = "";
        this.g = new LinkedHashMap();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 598));
        this.i = new LinkedHashMap();
        this.j = "ADVEditorSoundEffectDataComponent";
    }

    @Override // X.C1DUQ
    public final void AL0(int i, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.i.put(tabId, Integer.valueOf(i));
    }

    @Override // X.C1DUQ
    public final Observable<ArrayList<MusicBuzModel>> h10(final String mcId, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(mcId, "mcId");
        this.g.put(mcId, Boolean.TRUE);
        Observable<ArrayList<MusicBuzModel>> observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.infini.music.soundeffect.ADVEditorSoundEffectDataComponent$refresh$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<ArrayList<MusicBuzModel>> emitter) {
                ArrayList<MusicBuzModel> arrayList;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                Map<String, ArrayList<MusicBuzModel>> map = this.LIZ.d.get();
                if (map != null) {
                    arrayList = map.get(mcId);
                } else {
                    arrayList = null;
                }
                if (z && arrayList != null && !arrayList.isEmpty()) {
                    emitter.onNext(arrayList);
                    Log log = Log.INSTANCE;
                    String str = this.LIZ.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("refresh ");
                    sb.append(mcId);
                    sb.append(", use cache size： ");
                    sb.append(arrayList.size());
                    log.d(str, StringBuilderCache.release(sb));
                    emitter.onComplete();
                    return;
                }
                ADVEditorSoundEffectDataComponent.u0(this.LIZ, mcId, 0, z2, 4).observeOn(Schedulers.io()).subscribe(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(emitter, (ObservableEmitter<ArrayList<MusicBuzModel>>) 386), 41), new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(emitter, (ObservableEmitter<ArrayList<MusicBuzModel>>) 387), 41), new AActionS574S0100000_8(emitter, 1));
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static Observable u0(final ADVEditorSoundEffectDataComponent aDVEditorSoundEffectDataComponent, final String str, final int i, boolean z, int i2) {
        final int i3;
        final boolean z2 = z;
        if ((i2 & 4) != 0) {
            i3 = aDVEditorSoundEffectDataComponent.b;
        } else {
            i3 = 0;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        aDVEditorSoundEffectDataComponent.getClass();
        Observable observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: X.0SQU
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<ArrayList<MusicBuzModel>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                this.LIZ.t0(str, i, i3, z2, ((C0SQT) ADVEditorSupportSoundEffect.LIZ.getValue()).LIZLLL(), emitter);
            }
        }).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public final void t0(final String str, final int i, final int i2, final boolean z, final int i3, final ObservableEmitter<ArrayList<MusicBuzModel>> observableEmitter) {
        Log log = Log.INSTANCE;
        String str2 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request sound effect list ");
        sb.append(str);
        sb.append(", cursor ");
        sb.append(((LinkedHashMap) this.e).get(str));
        log.d(str2, StringBuilderCache.release(sb));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = MusicApiService.LIZ;
        MusicApiService.LJI(i, i2, str).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS96S0100000_8(new Function1<MusicList, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.soundeffect.ADVEditorSoundEffectDataComponent$realRequestSoundEffectList$dispose$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicList musicList) {
                boolean z2;
                Map<String, ArrayList<MusicBuzModel>> map;
                ArrayList<MusicBuzModel> arrayList;
                MusicList musicList2 = musicList;
                ADVEditorSoundEffectDataComponent aDVEditorSoundEffectDataComponent = this.this$0;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String str3 = str;
                int i4 = i2;
                int iIntValue = 0;
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ADVEditorSoundEffectDataComponent.s0(aDVEditorSoundEffectDataComponent, 1, jCurrentTimeMillis2, str3, i4, z2, z, null, 192);
                if (musicList2 == null) {
                    ADVEditorSoundEffectDataComponent aDVEditorSoundEffectDataComponent2 = this.this$0;
                    String str4 = str;
                    Integer num = (Integer) ((LinkedHashMap) aDVEditorSoundEffectDataComponent2.e).get(str4);
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    aDVEditorSoundEffectDataComponent2.t0(str4, iIntValue, i2, z, i3 - 1, observableEmitter);
                } else {
                    ADVEditorSoundEffectDataComponent aDVEditorSoundEffectDataComponent3 = this.this$0;
                    String str5 = str;
                    aDVEditorSoundEffectDataComponent3.getClass();
                    ArrayList<MusicBuzModel> arrayList2 = new ArrayList<>();
                    List<Music> items = musicList2.getItems();
                    if (items != null) {
                        for (Music music : items) {
                            C2259771DQe c2259771DQe = MusicBuzModel.Companion;
                            Intrinsics.checkNotNull(music);
                            c2259771DQe.getClass();
                            MusicBuzModel musicBuzModelLIZ = C2259771DQe.LIZ(music);
                            musicBuzModelLIZ.setCategoryID(str5);
                            arrayList2.add(musicBuzModelLIZ);
                        }
                    }
                    this.this$0.e.put(str, Integer.valueOf(musicList2.getCursor()));
                    if (!arrayList2.isEmpty()) {
                        ObservableEmitter<ArrayList<MusicBuzModel>> observableEmitter2 = observableEmitter;
                        if (observableEmitter2 != null) {
                            observableEmitter2.onNext(arrayList2);
                        }
                        ADVEditorSoundEffectDataComponent aDVEditorSoundEffectDataComponent4 = this.this$0;
                        String str6 = str;
                        int i5 = i;
                        if (aDVEditorSoundEffectDataComponent4.d.get() == null) {
                            aDVEditorSoundEffectDataComponent4.d = new SoftReference<>(new LinkedHashMap());
                        }
                        if (i5 == 0 && (map = aDVEditorSoundEffectDataComponent4.d.get()) != null && (arrayList = map.get(str6)) != null) {
                            arrayList.clear();
                        }
                        Map<String, ArrayList<MusicBuzModel>> map2 = aDVEditorSoundEffectDataComponent4.d.get();
                        if (map2 != null) {
                            ArrayList<MusicBuzModel> arrayList3 = map2.get(str6);
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList<>();
                                map2.put(str6, arrayList3);
                            }
                            ArrayList<MusicBuzModel> arrayList4 = arrayList3;
                            if (i5 >= 0 && i5 < arrayList4.size()) {
                                arrayList4.addAll(i5, arrayList2);
                            } else {
                                arrayList4.addAll(arrayList2);
                            }
                        }
                        ObservableEmitter<ArrayList<MusicBuzModel>> observableEmitter3 = observableEmitter;
                        if (observableEmitter3 != null) {
                            observableEmitter3.onComplete();
                        }
                    } else if (i3 > 0) {
                        ADVEditorSoundEffectDataComponent aDVEditorSoundEffectDataComponent5 = this.this$0;
                        String str7 = str;
                        Integer num2 = (Integer) ((LinkedHashMap) aDVEditorSoundEffectDataComponent5.e).get(str7);
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        }
                        aDVEditorSoundEffectDataComponent5.t0(str7, iIntValue, i2, z, i3 - 1, observableEmitter);
                    } else {
                        ObservableEmitter<ArrayList<MusicBuzModel>> observableEmitter4 = observableEmitter;
                        if (observableEmitter4 != null) {
                            observableEmitter4.onNext(new ArrayList<>());
                        }
                        ObservableEmitter<ArrayList<MusicBuzModel>> observableEmitter5 = observableEmitter;
                        if (observableEmitter5 != null) {
                            observableEmitter5.onComplete();
                        }
                    }
                    if (!musicList2.isHasMore()) {
                        this.this$0.g.put(str, Boolean.FALSE);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 41), new AConsumerS96S0100000_8(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.soundeffect.ADVEditorSoundEffectDataComponent$realRequestSoundEffectList$dispose$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                boolean z2;
                Throwable th2 = th;
                ADVEditorSoundEffectDataComponent aDVEditorSoundEffectDataComponent = this.this$0;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String str3 = str;
                int i4 = i2;
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ADVEditorSoundEffectDataComponent.s0(aDVEditorSoundEffectDataComponent, 0, jCurrentTimeMillis2, str3, i4, z2, z, th2.getLocalizedMessage(), 64);
                ObservableEmitter<ArrayList<MusicBuzModel>> observableEmitter2 = observableEmitter;
                if (observableEmitter2 != null) {
                    observableEmitter2.onError(th2);
                }
                ObservableEmitter<ArrayList<MusicBuzModel>> observableEmitter3 = observableEmitter;
                if (observableEmitter3 != null) {
                    observableEmitter3.onComplete();
                }
                return Unit.INSTANCE;
            }
        }, 41));
    }

    public static void s0(ADVEditorSoundEffectDataComponent aDVEditorSoundEffectDataComponent, final int i, final long j, final String str, final int i2, final boolean z, final boolean z2, String str2, int i3) {
        final String str3 = str2;
        final Integer num = null;
        if ((i3 & 128) != 0) {
            str3 = null;
        }
        aDVEditorSoundEffectDataComponent.getClass();
        CreativeMonitorExperiment.LJII("tools_perf_sound_effect_list_network_request", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.soundeffect.ADVEditorSoundEffectDataComponent$mobSoundEffectListRequest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam("duration", (int) j);
                creativeMobEvent.appendParam("category_id", str);
                creativeMobEvent.appendParam("count", i2);
                Integer num2 = 1;
                if (!z) {
                    num2 = 0;
                }
                creativeMobEvent.appendParam("is_first_screen", num2.intValue());
                Integer num3 = num;
                if (num3 != null) {
                    creativeMobEvent.appendParam("error_code", num3.intValue());
                }
                String str4 = str3;
                if (str4 != null) {
                    creativeMobEvent.appendParam("error_msg", str4);
                }
                creativeMobEvent.appendParam("is_prefetch", Boolean.valueOf(z2));
                creativeMobEvent.appendParam("is_advanced_edit", 1);
                return Unit.INSTANCE;
            }
        });
    }
}
