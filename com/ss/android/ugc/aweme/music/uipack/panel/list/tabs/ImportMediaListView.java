package com.ss.android.ugc.aweme.music.uipack.panel.list.tabs;

import X.C08NG;
import X.C0MDN;
import X.C0R66;
import X.C0RYG;
import X.C0XNL;
import X.C1473905j4;
import X.C1DNR;
import X.C1DOE;
import X.C1DPZ;
import X.C1DSB;
import X.C1DTC;
import X.C1DTO;
import X.C1DU3;
import X.C2259101DNp;
import X.C2259921DQt;
import X.C2260481DSx;
import X.C2260501DSz;
import X.C2381809Ev;
import X.C383290Etg;
import X.C532600Knv;
import X.C545800LLz;
import X.C639020OvB;
import X.C703600Rc3;
import X.C703610Rc4;
import X.InterfaceC2259321DOl;
import X.InterfaceC2260471DSw;
import X.InterfaceC2260511DTa;
import X.InterfaceC2260521DTb;
import Y.AConsumerS135S0100000_48;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.From;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.adapter.Style;
import com.ss.android.ugc.aweme.music.uipack.view.helper.MusicPanelPopoverHelper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVLocalMediaService;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.music_legacy.MusicProviderConfig;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ImportMediaListView extends FrameLayout implements InterfaceC2260521DTb<FrameLayout> {
    public static final /* synthetic */ int w = 0;
    public final View a;
    public final InterfaceC2260511DTa b;
    public final C1DTO c;
    public final MutableLiveData<Triple<Integer, Integer, Intent>> d;
    public FrameLayout e;
    public RecyclerView f;
    public C2260501DSz g;
    public DmtLoadingLayout h;
    public CompositeDisposable i;
    public int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11406m;
    public boolean n;
    public boolean o;
    public List<String> p;
    public C1DTC q;
    public InterfaceC2260471DSw r;
    public C1DU3 s;

    /* renamed from: t, reason: collision with root package name */
    public MusicEditMobParams f11407t;
    public final Lazy u;
    public final Lazy v;

    private final int getMusicLyricsStatus() {
        return 0;
    }

    private final int getMusicStickerStatus() {
        return 0;
    }

    @Override // X.InterfaceC2260521DTb
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC2260521DTb
    public final void LIZIZ(boolean z) {
    }

    @Override // X.InterfaceC2260521DTb
    public final void LIZJ(int i) {
    }

    public int getCurrentMusicSelectTab() {
        return 4;
    }

    public String getTabName() {
        return "import";
    }

    @Override // X.InterfaceC2260521DTb
    public final void refreshData() {
    }

    @Override // X.InterfaceC2260521DTb
    public void setEnableImageBeat(boolean z) {
    }

    @Override // X.InterfaceC2260521DTb
    public void setVideoDuration(long j) {
    }

    public final C1DTO getConfigData() {
        return this.c;
    }

    public final C1DTC getMusicContentViewListener() {
        return this.q;
    }

    public final InterfaceC2260511DTa getMusicPanelListConfig() {
        return this.b;
    }

    public final MutableLiveData<Triple<Integer, Integer, Intent>> getOnActivityResult() {
        return this.d;
    }

    public final View getRootGroupView() {
        return this.a;
    }

    private final InterfaceC2259321DOl getImportMediaListenerImpl() {
        return new C1DNR(this);
    }

    public final C08NG getItemClickListenerImpl() {
        return new C08NG() { // from class: X.1DSv
            @Override // X.C08NG
            public final void LIZIZ() {
            }

            @Override // X.C08NG
            public final void LIZJ(View ivCollect, MusicBuzModel musicBuzModel) {
                Intrinsics.checkNotNullParameter(ivCollect, "ivCollect");
            }

            @Override // X.C08NG
            public final void LJI(View ivLyrics, MusicBuzModel musicBuzModel) {
                Intrinsics.checkNotNullParameter(ivLyrics, "ivLyrics");
            }

            @Override // X.C08NG
            public final void LJ(int i) {
                C2260501DSz c2260501DSz = this.LIZ.g;
                if (c2260501DSz == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c2260501DSz = null;
                }
                MusicBuzModel musicBuzModelLLLLL = c2260501DSz.LLLLL(i);
                InterfaceC2260471DSw interfaceC2260471DSw = this.LIZ.r;
                if (interfaceC2260471DSw != null) {
                    interfaceC2260471DSw.LJJIL(musicBuzModelLLLLL);
                }
            }

            @Override // X.C08NG
            public final void LIZ(int i, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ.LJIIIIZZ(i);
            }

            @Override // X.C08NG
            public final void LIZLLL(View view, MusicBuzModel musicBuzModel) {
                Intrinsics.checkNotNullParameter(view, "view");
                RecyclerView recyclerView = this.LIZ.f;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView = null;
                }
                recyclerView.setEnabled(false);
                InterfaceC2260471DSw interfaceC2260471DSw = this.LIZ.r;
                if (interfaceC2260471DSw != null) {
                    interfaceC2260471DSw.LJJJ(musicBuzModel);
                }
            }

            @Override // X.C08NG
            public final void LJFF(int i, Point pressPoint, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(pressPoint, "pressPoint");
                C2260501DSz c2260501DSz = this.LIZ.g;
                From from = null;
                if (c2260501DSz == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c2260501DSz = null;
                }
                MusicBuzModel musicBuzModelLLLLL = c2260501DSz.LLLLL(i);
                if (musicBuzModelLLLLL != null) {
                    from = musicBuzModelLLLLL.getFrom();
                }
                if (from == From.EXTRACT && musicBuzModelLLLLL != null) {
                    this.LIZ.LJIIIZ(i, pressPoint, view);
                    C559490LqC.LIZIZ(30L);
                }
            }
        };
    }

    private final String getMusicSelectFrom() {
        if (this.o) {
            return "edit_page_import";
        }
        return "shoot_page_import";
    }

    private final MusicPanelPopoverHelper getPopoverHelper() {
        return (MusicPanelPopoverHelper) this.v.getValue();
    }

    private final C1DOE getSelectMediaBean() {
        return (C1DOE) this.u.getValue();
    }

    @Override // X.InterfaceC2260521DTb
    public int getCurrentIndex() {
        C2260501DSz c2260501DSz = this.g;
        if (c2260501DSz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c2260501DSz = null;
        }
        return c2260501DSz.f;
    }

    public final MusicBuzModel getCurrentSelectMusic() {
        C1DTC c1dtc = this.q;
        if (c1dtc != null) {
            return c1dtc.LJI();
        }
        return null;
    }

    public final int getNextPlayIndex() {
        C2260501DSz c2260501DSz = this.g;
        if (c2260501DSz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c2260501DSz = null;
        }
        return c2260501DSz.g;
    }

    @Override // X.InterfaceC2260521DTb
    public RecyclerView getRvwMusicContainer() {
        RecyclerView recyclerView = this.f;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            return null;
        }
        return recyclerView;
    }

    private final MusicBuzModel getNextPlayMusic() {
        C2260501DSz c2260501DSz = this.g;
        if (c2260501DSz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c2260501DSz = null;
        }
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(c2260501DSz.e, c2260501DSz.g);
        if (!(orNull instanceof MusicBuzModel)) {
            return null;
        }
        return (MusicBuzModel) orNull;
    }

    public final void LJI() {
        boolean z;
        LifecycleOwner lifecycleOwnerLIZLLL;
        if (!this.n) {
            this.j = UnitUtils.dp2px(277.0d);
            this.l = C545800LLz.LIZJ(getContext());
            boolean zLIZIZ = C545800LLz.LIZIZ(getContext());
            this.f11406m = zLIZIZ;
            if (this.l && zLIZIZ) {
                z = true;
            } else {
                z = false;
            }
            this.k = z;
            Object context = getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwnerLIZLLL = (LifecycleOwner) context) != null) {
                if (lifecycleOwnerLIZLLL instanceof FragmentActivity) {
                    View view = this.a;
                    ComponentActivity componentActivity = (ComponentActivity) lifecycleOwnerLIZLLL;
                    Intrinsics.checkNotNullParameter(componentActivity, "default");
                    lifecycleOwnerLIZLLL = C0R66.LIZLLL(view, componentActivity);
                }
                MutableLiveData<Triple<Integer, Integer, Intent>> mutableLiveData = this.d;
                if (mutableLiveData != null) {
                    mutableLiveData.observe(lifecycleOwnerLIZLLL, new C383290Etg(new ALambdaS923S0100000_39(this, 482)));
                }
            }
            this.n = true;
        }
        LJIIJ();
    }

    public final void LJIIJ() {
        boolean z;
        this.l = C545800LLz.LIZJ(getContext());
        boolean zLIZIZ = C545800LLz.LIZIZ(getContext());
        this.f11406m = zLIZIZ;
        if (this.l && zLIZIZ) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
        ArrayList arrayList = new ArrayList();
        C2260501DSz c2260501DSz = null;
        if (!this.l && !this.f11406m) {
            DmtLoadingLayout dmtLoadingLayout = this.h;
            if (dmtLoadingLayout != null) {
                dmtLoadingLayout.setVisibility(8);
            }
            RecyclerView recyclerView = this.f;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            recyclerView.setPadding(0, 0, 0, 0);
            C2260481DSx c2260481DSx = new C2260481DSx();
            c2260481DSx.LIZ = this.j;
            Style style = Style.NO_ALL_PERMISSION;
            Intrinsics.checkNotNullParameter(style, "<set-?>");
            c2260481DSx.LIZIZ = style;
            arrayList.add(c2260481DSx);
            C2260501DSz c2260501DSz2 = this.g;
            if (c2260501DSz2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                c2260501DSz = c2260501DSz2;
            }
            c2260501DSz.getClass();
            ((ArrayList) c2260501DSz.e).clear();
            ((ArrayList) c2260501DSz.e).addAll(arrayList);
            c2260501DSz.notifyDataSetChanged();
            return;
        }
        DmtLoadingLayout dmtLoadingLayout2 = this.h;
        if (dmtLoadingLayout2 != null) {
            dmtLoadingLayout2.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setPadding(0, UnitUtils.dp2px(6.0d), 0, 0);
        C2260501DSz c2260501DSz3 = this.g;
        if (c2260501DSz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            c2260501DSz = c2260501DSz3;
        }
        c2260501DSz.getClass();
        ((ArrayList) c2260501DSz.e).clear();
        ((ArrayList) c2260501DSz.e).addAll(arrayList);
        c2260501DSz.notifyDataSetChanged();
        if (!this.i.isDisposed()) {
            this.i.dispose();
        }
        this.i = new CompositeDisposable();
        this.i.add(Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView$requestData$2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r24v0, types: [io.reactivex.Emitter, io.reactivex.ObservableEmitter<java.util.List<com.ss.android.ugc.aweme.music.new_model.MusicBuzModel>>, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r7v4, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r7v5, types: [java.util.Collection] */
            /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<MusicBuzModel>> it) {
                ?? EmptyList;
                IAVLocalMediaService iAVLocalMediaServiceLocalMediaService;
                List<MediaModel> musicList;
                File[] fileArrListFiles;
                Intrinsics.checkNotNullParameter(it, "it");
                ArrayList arrayList2 = new ArrayList();
                if (this.LIZ.l) {
                    ArrayList arrayList3 = new ArrayList();
                    MusicProviderConfig.LIZ.getClass();
                    File file = new File((String) MusicProviderConfig.LIZLLL.getValue());
                    if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                        if (fileArrListFiles.length > 1) {
                            ArraysKt___ArraysJvmKt.sortWith(fileArrListFiles, new Comparator() { // from class: X.02QU
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t2, T t3) {
                                    return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(-((File) t2).lastModified()), Long.valueOf(-((File) t3).lastModified()));
                                }
                            });
                        }
                        for (File file2 : fileArrListFiles) {
                            Intrinsics.checkNotNull(file2);
                            C532600Knv c532600Knv = new C532600Knv();
                            c532600Knv.LIZ = FilesKt__UtilsKt.getNameWithoutExtension(file2);
                            c532600Knv.LJII = file2.getPath();
                            c532600Knv.LJFF = C2259921DQt.LIZIZ(file2.getPath());
                            From from = From.EXTRACT;
                            Intrinsics.checkNotNullParameter(from, "<set-?>");
                            c532600Knv.LJIIIIZZ = from;
                            arrayList3.add(c532600Knv);
                        }
                    }
                    arrayList2.addAll(arrayList3);
                }
                ImportMediaListView importMediaListView = this.LIZ;
                if (importMediaListView.f11406m) {
                    Context context = importMediaListView.getContext();
                    AFLambdaS365S0000000_12 aFLambdaS365S0000000_12 = AFLambdaS365S0000000_12.get$arr$(531);
                    if (context == null) {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        C0RYG c0ryg = new C0RYG(null, 0L, 0L, null, "mime_type in ('audio/mpeg','audio/wav', 'audio/mpeg3','audio/x-mpeg-3', 'video/x-mpeg')", null, false, false, 1007);
                        IExternalService orNull = IExternalService.Companion.getOrNull();
                        if (orNull != null && (iAVLocalMediaServiceLocalMediaService = orNull.localMediaService()) != null && (musicList = iAVLocalMediaServiceLocalMediaService.getMusicList(context, -1, -1, c0ryg, "local_music")) != null) {
                            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(musicList, 10));
                            Iterator<T> it2 = musicList.iterator();
                            while (it2.hasNext()) {
                                arrayList4.add(C703600Rc3.LIZ((MediaModel) it2.next()));
                            }
                            ArrayList arrayList5 = new ArrayList();
                            Iterator it3 = arrayList4.iterator();
                            while (it3.hasNext()) {
                                Object next = it3.next();
                                if (aFLambdaS365S0000000_12 == null || ((Boolean) aFLambdaS365S0000000_12.invoke(next)).booleanValue()) {
                                    arrayList5.add(next);
                                }
                            }
                            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
                            Iterator it4 = arrayList5.iterator();
                            while (it4.hasNext()) {
                                C703610Rc4 c703610Rc4 = (C703610Rc4) it4.next();
                                C532600Knv c532600Knv2 = new C532600Knv();
                                C1DPZ.LIZ(c532600Knv2, c703610Rc4);
                                From from2 = From.LOCAL;
                                Intrinsics.checkNotNullParameter(from2, "<set-?>");
                                c532600Knv2.LJIIIIZZ = from2;
                                EmptyList.add(c532600Knv2);
                            }
                        } else {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                    }
                    arrayList2.addAll(EmptyList);
                }
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add(C1DPZ.LIZIZ((C532600Knv) it5.next()));
                    }
                    it.onNext(arrayList6);
                    return;
                }
                it.onNext(CollectionsKt__CollectionsKt.emptyList());
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 285), 59), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(455), 59)));
    }

    public final void setMusicContentViewListener(C1DTC c1dtc) {
        this.q = c1dtc;
    }

    public final void setMusicItemListener(C1DU3 c1du3) {
        this.s = c1du3;
    }

    public final void setOnMusicPanelListClickListener(InterfaceC2260471DSw interfaceC2260471DSw) {
        this.r = interfaceC2260471DSw;
    }

    public void setMusicEditMobParams(MusicEditMobParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f11407t = params;
    }

    @Override // X.InterfaceC2260521DTb
    public void setMvThemeMusicIds(List<String> musicIds) {
        Intrinsics.checkNotNullParameter(musicIds, "musicIds");
        this.p = musicIds;
    }

    public final MusicBuzModel LJFF(int i) {
        C2260501DSz c2260501DSz = this.g;
        if (c2260501DSz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c2260501DSz = null;
        }
        return c2260501DSz.LLLLL(i);
    }

    public final void setSelectedPosition(int i) {
        C2260501DSz c2260501DSz = this.g;
        if (c2260501DSz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c2260501DSz = null;
        }
        C2260501DSz.LLLLLILLIL(c2260501DSz, i);
    }

    private final void setupConfigData(C1DTO c1dto) {
        setMusicItemListener(c1dto.LIZ);
        setOnMusicPanelListClickListener(c1dto.LIZIZ);
        setMusicContentViewListener(c1dto.LIZJ);
        setMusicEditMobParams(c1dto.LJII);
        this.o = c1dto.LJ;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.lis.tab3.ImportMediaListView", "com_ss_android_ugc_aweme_music_uipack_panel_list_tabs_ImportMediaListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(boolean z) {
        C2260501DSz c2260501DSz = this.g;
        if (c2260501DSz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c2260501DSz = null;
        }
        c2260501DSz.getClass();
        C2260501DSz.LLLLLILLIL(c2260501DSz, -1);
        c2260501DSz.f = -1;
        c2260501DSz.g = -1;
        if (z) {
            List<Object> list = c2260501DSz.e;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof MusicBuzModel) {
                    arrayList.add(next);
                }
            }
            int iLIZ = C2259101DNp.LIZ(arrayList, getCurrentSelectMusic());
            c2260501DSz.f = iLIZ;
            c2260501DSz.LLLLLIL(iLIZ, false);
            C2260501DSz.LLLLLILLIL(c2260501DSz, iLIZ);
        }
    }

    public final void LJ(MusicBuzModel musicBuzModel) {
        String mid;
        String str;
        MusicBuzModel currentSelectMusic = getCurrentSelectMusic();
        if (currentSelectMusic == null) {
            return;
        }
        Music music = musicBuzModel.getMusic();
        if (music != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        if (!Intrinsics.areEqual(mid, currentSelectMusic.getMusic().getMid())) {
            return;
        }
        MusicBuzModel.MusicType musicType = musicBuzModel.getMusicType();
        MusicBuzModel.MusicType musicType2 = MusicBuzModel.MusicType.LOCAL;
        if (musicType == musicType2 && currentSelectMusic.getMusicType() == musicType2 && !Intrinsics.areEqual(musicBuzModel.getLocalPath(), currentSelectMusic.getLocalPath())) {
            return;
        }
        C1DTC musicContentViewListener = getMusicContentViewListener();
        if (musicContentViewListener != null) {
            musicContentViewListener.LJFF(0);
        }
        InterfaceC2260471DSw interfaceC2260471DSw = this.r;
        if (interfaceC2260471DSw != null) {
            if (getCurrentMusicSelectTab() == 0) {
                str = "recommend";
            } else {
                str = "recommend_favourite";
            }
            interfaceC2260471DSw.LJIJJ(null, str, false, false, false);
        }
        C2260501DSz c2260501DSz = this.g;
        if (c2260501DSz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c2260501DSz = null;
        }
        c2260501DSz.getClass();
        C2260501DSz.LLLLLILLIL(c2260501DSz, -1);
        c2260501DSz.f = -1;
        c2260501DSz.g = -1;
        C1DTC c1dtc = this.q;
        if (c1dtc != null) {
            c1dtc.LIZJ(null);
        }
        C1DTC c1dtc2 = this.q;
        if (c1dtc2 != null) {
            c1dtc2.LJII(4);
        }
        InterfaceC2260471DSw interfaceC2260471DSw2 = this.r;
        if (interfaceC2260471DSw2 != null) {
            interfaceC2260471DSw2.LJIIL(-1, null, null);
        }
    }

    public final void LJIIIIZZ(int i) {
        String mid;
        boolean zOptBoolean;
        String mid2;
        String extra;
        Music music;
        String extra2;
        View viewFindViewByPosition;
        String musicName;
        Music music2;
        Music music3;
        String mid3;
        MusicBuzModel musicBuzModelLJFF = LJFF(i);
        if (musicBuzModelLJFF == null) {
            return;
        }
        boolean zOptBoolean2 = false;
        String str = "";
        if (getCurrentIndex() == getNextPlayIndex() && getCurrentIndex() == i) {
            if (C2381809Ev.LIZ(this.p)) {
                MusicBuzModel musicBuzModelLJFF2 = LJFF(i);
                if (musicBuzModelLJFF2 != null && (music3 = musicBuzModelLJFF2.getMusic()) != null && (mid3 = music3.getMid()) != null) {
                    str = mid3;
                }
                if (!this.b.LJIILL()) {
                    this.b.LJIILJJIL(str, getTabName(), false);
                    return;
                }
                this.b.LJIILJJIL(str, getTabName(), true);
                RecyclerView recyclerView = this.f;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView = null;
                }
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i)) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(getContext().getResources().getString(R.string.__res_0x7f1123ab));
                    MusicBuzModel musicBuzModelLJFF3 = LJFF(i);
                    if (musicBuzModelLJFF3 != null && (music2 = musicBuzModelLJFF3.getMusic()) != null) {
                        musicName = music2.getMusicName();
                    } else {
                        musicName = null;
                    }
                    sb.append(musicName);
                    C1473905j4.LIZ(viewFindViewByPosition, StringBuilderCache.release(sb));
                }
                C1DTC c1dtc = this.q;
                if (c1dtc != null) {
                    c1dtc.LIZJ(null);
                }
                setSelectedPosition(-1);
                C2260501DSz c2260501DSz = this.g;
                if (c2260501DSz == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c2260501DSz = null;
                }
                c2260501DSz.LLLLLIL(-1, false);
                InterfaceC2260471DSw interfaceC2260471DSw = this.r;
                if (interfaceC2260471DSw != null) {
                    interfaceC2260471DSw.LJIIL(getCurrentMusicSelectTab(), null, null);
                }
                InterfaceC2260471DSw interfaceC2260471DSw2 = this.r;
                if (interfaceC2260471DSw2 == null) {
                    return;
                }
                interfaceC2260471DSw2.LJJJJ(1, musicBuzModelLJFF2);
                return;
            }
            return;
        }
        C1DTC musicContentViewListener = getMusicContentViewListener();
        if (musicContentViewListener != null) {
            musicContentViewListener.LIZ(getCurrentMusicSelectTab());
        }
        C1DU3 c1du3 = this.s;
        if (c1du3 != null) {
            c1du3.LLII(musicBuzModelLJFF, i, 0, getTabName());
        }
        C2260501DSz c2260501DSz2 = this.g;
        if (c2260501DSz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c2260501DSz2 = null;
        }
        c2260501DSz2.LLLLLIL(i, true);
        C1DTC c1dtc2 = this.q;
        if (c1dtc2 != null) {
            c1dtc2.LIZJ(musicBuzModelLJFF);
        }
        Music music4 = musicBuzModelLJFF.getMusic();
        if (music4 != null) {
            mid = music4.getMid();
        } else {
            mid = null;
        }
        if (musicBuzModelLJFF.getFrom() == From.LOCAL) {
            From from = musicBuzModelLJFF.getFrom();
            ALambdaS270S0300000_48 aLambdaS270S0300000_48 = new ALambdaS270S0300000_48(musicBuzModelLJFF, this, musicBuzModelLJFF, 15);
            String localPath = musicBuzModelLJFF.getLocalPath();
            String str2 = this.f11407t.LIZ;
            if (str2 == null || str2.length() == 0 || localPath == null || localPath.length() == 0) {
                aLambdaS270S0300000_48.invoke(null);
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDN.LIZ, null, new ImportMediaListView$tryCopyLocalMusicToDraft$1(aLambdaS270S0300000_48, localPath, from, str2, null), 2, null);
            }
        } else {
            LJII(musicBuzModelLJFF.getLocalPath(), musicBuzModelLJFF);
        }
        int currentIndex = getCurrentIndex();
        String tabName = getTabName();
        String musicSelectFrom = getMusicSelectFrom();
        MusicEditMobParams musicEditMobParams = this.f11407t;
        musicBuzModelLJFF.getPresenterDuration();
        musicBuzModelLJFF.getMusic();
        Music music5 = musicBuzModelLJFF.getMusic();
        if (music5 != null) {
            music5.getPreviewStartTime();
        }
        boolean zBooleanValue = ((Boolean) C639020OvB.LIZ(null).getFirst()).booleanValue();
        musicBuzModelLJFF.getPresenterDuration();
        musicBuzModelLJFF.getMusic();
        Music music6 = musicBuzModelLJFF.getMusic();
        if (music6 != null) {
            music6.getPreviewStartTime();
        }
        Double d = (Double) C639020OvB.LIZ(null).getSecond();
        Music music7 = musicBuzModelLJFF.getMusic();
        if (music7 != null && (extra2 = music7.getExtra()) != null) {
            zOptBoolean = new JSONObject(extra2).optBoolean("from_replace_similar", false);
        } else {
            zOptBoolean = false;
        }
        C1DSB.LJII(musicEditMobParams, mid, 0, currentIndex, tabName, musicSelectFrom, zBooleanValue, d, Boolean.valueOf(zOptBoolean));
        MusicBuzModel musicBuzModelLJFF4 = LJFF(i);
        if (musicBuzModelLJFF4 == null || (music = musicBuzModelLJFF4.getMusic()) == null || (mid2 = music.getMid()) == null) {
            mid2 = "";
        }
        MusicEditMobParams musicEditMobParams2 = this.f11407t;
        String tabName2 = getTabName();
        String musicSelectFrom2 = getMusicSelectFrom();
        musicBuzModelLJFF.getPresenterDuration();
        musicBuzModelLJFF.getMusic();
        Music music8 = musicBuzModelLJFF.getMusic();
        if (music8 != null) {
            music8.getPreviewStartTime();
        }
        boolean zBooleanValue2 = ((Boolean) C639020OvB.LIZ(null).getFirst()).booleanValue();
        musicBuzModelLJFF.getPresenterDuration();
        musicBuzModelLJFF.getMusic();
        Music music9 = musicBuzModelLJFF.getMusic();
        if (music9 != null) {
            music9.getPreviewStartTime();
        }
        Double d2 = (Double) C639020OvB.LIZ(null).getSecond();
        Music music10 = musicBuzModelLJFF.getMusic();
        if (music10 != null && (extra = music10.getExtra()) != null) {
            zOptBoolean2 = new JSONObject(extra).optBoolean("from_replace_similar", false);
        }
        C1DSB.LJI(musicEditMobParams2, mid2, 0, i, tabName2, false, musicSelectFrom2, zBooleanValue2, d2, Boolean.valueOf(zOptBoolean2));
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (i != 0 || !this.n) {
            return;
        }
        LIZLLL(true);
        if (this.k) {
            return;
        }
        this.l = C545800LLz.LIZJ(getContext());
        boolean zLIZIZ = C545800LLz.LIZIZ(getContext());
        this.f11406m = zLIZIZ;
        if (this.l || zLIZIZ) {
            LJIIJ();
        }
    }

    public final void LJII(String str, MusicBuzModel musicBuzModel) {
        String mid;
        String mid2;
        Music music;
        Music music2;
        MusicBuzModel nextPlayMusic = getNextPlayMusic();
        C2260501DSz c2260501DSz = null;
        if (nextPlayMusic != null && (music2 = nextPlayMusic.getMusic()) != null) {
            mid = music2.getMid();
        } else {
            mid = null;
        }
        if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null) {
            mid2 = music.getMid();
        } else {
            mid2 = null;
        }
        if (!Intrinsics.areEqual(mid, mid2)) {
            return;
        }
        InterfaceC2260471DSw interfaceC2260471DSw = this.r;
        if (interfaceC2260471DSw != null) {
            interfaceC2260471DSw.LJIIL(getCurrentMusicSelectTab(), musicBuzModel, str);
        }
        InterfaceC2260471DSw interfaceC2260471DSw2 = this.r;
        if (interfaceC2260471DSw2 != null) {
            interfaceC2260471DSw2.LJJJJ(0, musicBuzModel);
        }
        C2260501DSz c2260501DSz2 = this.g;
        if (c2260501DSz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            c2260501DSz = c2260501DSz2;
        }
        c2260501DSz.LLLLJI();
        setSelectedPosition(getNextPlayIndex());
        C1DTC musicContentViewListener = getMusicContentViewListener();
        if (musicContentViewListener != null) {
            musicContentViewListener.LJII(getCurrentMusicSelectTab());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(int r9, android.graphics.Point r10, android.view.View r11) {
        /*
            r8 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r8.f
            r1 = 0
            if (r0 != 0) goto Lb
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        Lb:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            if (r0 == 0) goto L4f
            int r0 = r0.findLastVisibleItemPosition()
        L17:
            if (r9 != r0) goto L4c
            X.1DSz r0 = r8.g
            if (r0 != 0) goto L4a
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L22:
            int r1 = r1.getItemCount()
            r0 = 5
            if (r1 < r0) goto L4c
            r4 = 48
        L2b:
            android.content.Context r2 = r8.getContext()
            java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            android.app.Activity r2 = (android.app.Activity) r2
            com.ss.android.ugc.aweme.music.uipack.view.helper.MusicPanelPopoverHelper r1 = r8.getPopoverHelper()
            r6 = 4
            kotlin.jvm.internal.ALambdaS144S0101000_48 r7 = new kotlin.jvm.internal.ALambdaS144S0101000_48
            r0 = 2
            r7.<init>(r8, r9, r0)
            r1.getClass()
            r3 = r11
            r5 = r10
            com.ss.android.ugc.aweme.music.uipack.view.helper.MusicPanelPopoverHelper.LIZ(r2, r3, r4, r5, r6, r7)
            return
        L4a:
            r1 = r0
            goto L22
        L4c:
            r4 = 80
            goto L2b
        L4f:
            r0 = -1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView.LJIIIZ(int, android.graphics.Point, android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImportMediaListView(Context context, View view, InterfaceC2260511DTa musicPanelListConfig, C1DTO configData, MutableLiveData mutableLiveData) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
        Intrinsics.checkNotNullParameter(configData, "configData");
        FrameLayout frameLayout = null;
        this.a = view;
        this.b = musicPanelListConfig;
        this.c = configData;
        this.d = mutableLiveData;
        this.i = new CompositeDisposable();
        this.p = new ArrayList();
        this.f11407t = new MusicEditMobParams.Builder().LIZ();
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(395));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(394));
        setupConfigData(configData);
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d02fe, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cgo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lnu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 1, false));
        final InterfaceC2259321DOl importMediaListenerImpl = getImportMediaListenerImpl();
        C2260501DSz c2260501DSz = new C2260501DSz(getMusicLyricsStatus(), getMusicStickerStatus(), musicPanelListConfig, getItemClickListenerImpl(), importMediaListenerImpl);
        c2260501DSz.i = true;
        int itemCount = c2260501DSz.getItemCount();
        int i = c2260501DSz.f;
        if (i >= 0 && i < itemCount) {
            c2260501DSz.notifyItemChanged(i);
        }
        this.g = c2260501DSz;
        RecyclerView recyclerView3 = this.f;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        C2260501DSz c2260501DSz2 = this.g;
        if (c2260501DSz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c2260501DSz2 = null;
        }
        recyclerView3.setAdapter(c2260501DSz2);
        RecyclerView recyclerView4 = this.f;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setItemAnimator(null);
        FrameLayout frameLayout2 = this.e;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectContainer");
            frameLayout2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new DebounceOnClickListener() { // from class: X.1DPa
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                importMediaListenerImpl.UC();
            }
        });
        IMusicExternalService iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
        if (iMusicExternalService != null && iMusicExternalService.LJIIIIZZ().enableFontScaleModeInCamera()) {
            FrameLayout frameLayout3 = this.e;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectContainer");
            } else {
                frameLayout = frameLayout3;
            }
            iMusicExternalService.LJIIIIZZ().zoomView(frameLayout, true);
        }
        DmtLoadingLayout dmtLoadingLayout = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lnt);
        this.h = dmtLoadingLayout;
        if (dmtLoadingLayout != null) {
            dmtLoadingLayout.setStartAnimationAfterAttach(true);
        }
    }
}
