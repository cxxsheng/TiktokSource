package com.ss.android.ugc.aweme.tools.live.sticker;

import X.C0JXB;
import X.C0JXF;
import X.C0JXG;
import X.C0JXK;
import X.C0R3E;
import X.C0ROC;
import X.C0RRM;
import X.C0RSA;
import X.C0RVY;
import X.C1825270xUQ;
import X.C1826370xWC;
import X.C2268221DjV;
import X.C695950RBm;
import X.C700060RRh;
import X.C701160RVn;
import X.C701170RVo;
import X.InterfaceC1825350xUY;
import X.InterfaceC288860BDt;
import X.InterfaceC500110Jcc;
import X.InterfaceC700170RRs;
import Y.AConsumerS103S0100000_16;
import Y.AOSubscribeS762S0100000_9;
import Y.AOSubscribeS82S1100000_9;
import Y.AObjectS154S0100000_16;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.IStickerService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractStickerTracksContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.sticker.IStickerViewService;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.sticker.presenter.DefaultStickerDataManager;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.aweme.tools.live.sticker.LiveStickerModule;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public class StickerViewServiceImpl implements IStickerViewService {
    public static volatile StickerViewServiceImpl singletonServiceImplInstanceOfSPI;
    public C0JXB gameStateChangeListener;
    public LiveStickerModule liveStickerModule;
    public C0JXG pixelLoopStickerSafelyProcessor;
    public C0JXF stickerMobHelper;

    public static StickerViewServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (StickerViewServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new StickerViewServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public String getFaceTrackPath() {
        return "face_track.model";
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void hideStickerView() {
        C0ROC c0rocA;
        LiveStickerModule liveStickerModule = this.liveStickerModule;
        if (liveStickerModule != null && (c0rocA = liveStickerModule.A()) != null) {
            c0rocA.hide();
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public boolean isShowStickerView() {
        LiveStickerModule liveStickerModule = this.liveStickerModule;
        if (liveStickerModule != null && C700060RRh.LJ(liveStickerModule)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void release() {
        LiveStickerModule liveStickerModule = this.liveStickerModule;
        if (liveStickerModule != null) {
            this.stickerMobHelper = null;
            liveStickerModule.release();
            this.liveStickerModule = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public Observable<List<String>> getStickerCategoryList() {
        LiveStickerModule liveStickerModule = this.liveStickerModule;
        if (liveStickerModule == null) {
            return null;
        }
        liveStickerModule.getClass();
        Observable<List<String>> observableDoOnSubscribe = Observable.create(new AOSubscribeS762S0100000_9(liveStickerModule, 15)).subscribeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(liveStickerModule, 1160), 68));
        Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        return observableDoOnSubscribe;
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public String getStickerFilePath(IStickerService.FaceSticker faceSticker) {
        return faceSticker.localPath;
    }

    public static IStickerViewService createIStickerViewServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IStickerViewService.class, z);
        if (serviceFromMap != null) {
            return (IStickerViewService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void setOnGameStateChangeListener(C0JXB c0jxb) {
        this.gameStateChangeListener = c0jxb;
        LiveStickerModule liveStickerModule = this.liveStickerModule;
        if (liveStickerModule != null) {
            liveStickerModule.LJ(c0jxb);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void setStickerFilter(C0JXK filter) {
        C0RVY.LIZ.getClass();
        Intrinsics.checkNotNullParameter(filter, "filter");
        C0RVY.LIZIZ.add(filter);
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void setStickerMobHelper(C0JXF c0jxf) {
        this.stickerMobHelper = c0jxf;
        LiveStickerModule liveStickerModule = this.liveStickerModule;
        if (liveStickerModule != null) {
            liveStickerModule.A.a = c0jxf;
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void removeStickerFilter(C0JXK filter) {
        C0RVY.LIZ.getClass();
        Intrinsics.checkNotNullParameter(filter, "filter");
        Set<C0JXK> set = C0RVY.LIZIZ;
        if (set.contains(filter)) {
            set.remove(filter);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void setPixelLoopLiveStickerPresenterProcessor(C0JXG processor) {
        this.pixelLoopStickerSafelyProcessor = processor;
        LiveStickerModule liveStickerModule = this.liveStickerModule;
        if (liveStickerModule != null) {
            Intrinsics.checkNotNullParameter(processor, "processor");
            liveStickerModule.c(new C701160RVn(liveStickerModule.n, new C695950RBm(), new LiveStickerModule$addPixelLoopStickerSafelyProcessor$2(processor)));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public Observable<List<Effect>> getCategoryStickerList(String category) {
        LiveStickerModule liveStickerModule = this.liveStickerModule;
        if (liveStickerModule == null) {
            return null;
        }
        liveStickerModule.getClass();
        Intrinsics.checkNotNullParameter(category, "category");
        Observable<List<Effect>> observableDoOnSubscribe = Observable.create(new AOSubscribeS82S1100000_9(liveStickerModule, category, 6)).subscribeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(liveStickerModule, 1159), 68));
        Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        return observableDoOnSubscribe;
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void initLiveModuleIfNeeded(AppCompatActivity appCompatActivity, String str) {
        LiveStickerModule liveStickerModule = this.liveStickerModule;
        Effect currentEffect = null;
        if (liveStickerModule == null || liveStickerModule.n != appCompatActivity || !liveStickerModule.p.equals(str)) {
            LiveStickerModule liveStickerModule2 = this.liveStickerModule;
            if (liveStickerModule2 != null) {
                currentEffect = liveStickerModule2.r.getCurrentEffect();
                this.liveStickerModule.release();
            }
            this.liveStickerModule = new LiveStickerModule(appCompatActivity, appCompatActivity, str);
            if (currentEffect != null && this.liveStickerModule.r.i.LJIIJ().LIZIZ(currentEffect, false)) {
                this.liveStickerModule.r.b.LJIJI(currentEffect);
            }
        }
        C0JXF c0jxf = this.stickerMobHelper;
        if (c0jxf != null) {
            this.liveStickerModule.A.a = c0jxf;
        }
        C0JXB c0jxb = this.gameStateChangeListener;
        if (c0jxb != null) {
            this.liveStickerModule.LJ(c0jxb);
        }
        C0JXG c0jxg = this.pixelLoopStickerSafelyProcessor;
        if (c0jxg != null) {
            LiveStickerModule liveStickerModule3 = this.liveStickerModule;
            liveStickerModule3.getClass();
            liveStickerModule3.c(new C701160RVn(liveStickerModule3.n, new C695950RBm(), new LiveStickerModule$addPixelLoopStickerSafelyProcessor$2(c0jxg)));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void setPixelLoopDataAndUpdateUI(List<Pair<String, Boolean>> data, int i) {
        LiveStickerModule liveStickerModule = this.liveStickerModule;
        if (liveStickerModule != null) {
            liveStickerModule.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            InterfaceC700170RRs interfaceC700170RRsFindStickerHandler = liveStickerModule.findStickerHandler(AFLambdaS371S0000000_16.get$arr$(484));
            if (!(interfaceC700170RRsFindStickerHandler instanceof C701160RVn)) {
                interfaceC700170RRsFindStickerHandler = null;
            }
            C701160RVn c701160RVn = (C701160RVn) interfaceC700170RRsFindStickerHandler;
            if (c701160RVn != null && !data.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = data.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (((CharSequence) pair.getFirst()).length() > 0) {
                        arrayList.add(new UploadPicData((String) pair.getFirst(), ((Boolean) pair.getSecond()).booleanValue()));
                    }
                }
                C701170RVo c701170RVo = c701160RVn.e;
                if (c701170RVo != null && !arrayList.isEmpty()) {
                    c701170RVo.LIZLLL.LLLLIL(i, arrayList);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void supplementInteractStickerStructs(BaseShortVideoContext baseShortVideoContext, Aweme aweme) {
        MainBusinessContext mainBusinessContext;
        InteractStickerTracksContext interactStickerContext;
        if (!(baseShortVideoContext instanceof VideoPublishEditModel) || aweme == null || (mainBusinessContext = ((VideoPublishEditModel) baseShortVideoContext).getMainBusinessContext()) == null || (interactStickerContext = mainBusinessContext.getInteractStickerContext()) == null) {
            return;
        }
        List interactStickerStructs = aweme.getInteractStickerStructs();
        if (interactStickerStructs == null) {
            interactStickerStructs = new ArrayList();
        }
        List<InteractStickerStruct> voteStructs = interactStickerContext.getVoteStructs();
        for (int i = 0; i < interactStickerStructs.size(); i++) {
            if (((InteractStickerStruct) interactStickerStructs.get(i)).getType() == 3) {
                return;
            }
        }
        if (voteStructs != null && !voteStructs.isEmpty()) {
            interactStickerStructs.addAll(voteStructs);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void showStickerView(AppCompatActivity appCompatActivity, String str, FrameLayout frameLayout, InterfaceC500110Jcc interfaceC500110Jcc) {
        showStickerView(appCompatActivity, appCompatActivity.getSupportFragmentManager(), str, frameLayout, interfaceC500110Jcc);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0RVW] */
    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void showStickerView(AppCompatActivity appCompatActivity, FragmentManager manager, String str, FrameLayout root, final InterfaceC500110Jcc interfaceC500110Jcc) {
        initLiveModuleIfNeeded(appCompatActivity, str);
        final LiveStickerModule liveStickerModule = this.liveStickerModule;
        if (liveStickerModule != null) {
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(manager, "manager");
            if (liveStickerModule.l == null || !Intrinsics.areEqual(liveStickerModule.x, root) || !Intrinsics.areEqual(liveStickerModule.y, manager)) {
                liveStickerModule.y = manager;
                liveStickerModule.x = root;
                C0RRM c0rrmRecordStickerViewFactory = C2268221DjV.LIZ().LJIILLIIL().getEffectService().recordStickerViewFactory((C1826370xWC) liveStickerModule.C.getValue(), liveStickerModule.r, liveStickerModule.f13612t, liveStickerModule.q.getValue(), liveStickerModule.A, liveStickerModule.B);
                AppCompatActivity appCompatActivity2 = liveStickerModule.n;
                C1825270xUQ c1825270xUQLIZ = c0rrmRecordStickerViewFactory.LIZ(appCompatActivity2, root, appCompatActivity2, manager);
                Object categoryProvider = liveStickerModule.B.LJII(null, InterfaceC1825350xUY.class);
                AppCompatActivity lifecycleOwner = liveStickerModule.n;
                Object favoriteProcessor = liveStickerModule.B.LJII(null, InterfaceC288860BDt.class);
                DefaultStickerDataManager stickerDataManager = liveStickerModule.r;
                Object stickerPreferences = liveStickerModule.B.LJII(null, C0R3E.class);
                Intrinsics.checkNotNullParameter(categoryProvider, "categoryProvider");
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(favoriteProcessor, "favoriteProcessor");
                Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
                Intrinsics.checkNotNullParameter(stickerPreferences, "stickerPreferences");
                c1825270xUQLIZ.ES(new StickerViewStateListener(interfaceC500110Jcc) { // from class: X.0RVV
                    public final C0GX3 a;
                    public final /* synthetic */ InterfaceC500110Jcc c;

                    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
                    public final void LIZIZ(View stickerView) {
                        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
                    }

                    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
                    public final void LJIILLIIL() {
                    }

                    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
                    public final void LJI(StickerViewStateListener.AnimateState state) {
                        C0GX3 c0gx3;
                        Intrinsics.checkNotNullParameter(state, "state");
                        if (state == StickerViewStateListener.AnimateState.AFTER_ANIMATE) {
                            InterfaceC500110Jcc interfaceC500110Jcc2 = this.c;
                            if (interfaceC500110Jcc2 != null) {
                                C1434690nKS.LIZIZ(this.b.r.getCurrentEffect());
                                C701060RVd c701060RVd = (C701060RVd) interfaceC500110Jcc2;
                                c701060RVd.LIZ.LIZ(c701060RVd.LIZIZ);
                            }
                            if (Intrinsics.areEqual("livestreaming", this.b.p)) {
                                String name = this.b.n.getClass().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "VideoRecordNewActivity", false, 2, (Object) null) && (c0gx3 = this.a) != null) {
                                    c0gx3.LJJIJIIJIL(this.b.u);
                                }
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
                    public final void LJII(StickerViewStateListener.AnimateState state) {
                        C0GX3 c0gx3;
                        IStickerService.FaceSticker faceStickerLIZIZ;
                        Intrinsics.checkNotNullParameter(state, "state");
                        if (state == StickerViewStateListener.AnimateState.BEFORE_ANIMATE) {
                            if (this.b.v && this.b.r.getCurrentEffect() != null && !Intrinsics.areEqual(this.b.r.getCurrentEffect(), this.b.w)) {
                                this.b.v = false;
                                LiveStickerModule liveStickerModule2 = this.b;
                                liveStickerModule2.w = liveStickerModule2.r.getCurrentEffect();
                                Effect currentEffect = this.b.r.getCurrentEffect();
                                if (currentEffect != null && (faceStickerLIZIZ = C1434690nKS.LIZIZ(currentEffect)) != null) {
                                    InterfaceC500110Jcc interfaceC500110Jcc2 = this.c;
                                    faceStickerLIZIZ.setUsedFromRecover(true);
                                    if (interfaceC500110Jcc2 != null) {
                                        ((C701060RVd) interfaceC500110Jcc2).LIZ.LIZIZ(C1434670nKQ.LIZ(faceStickerLIZIZ));
                                    }
                                }
                            }
                            InterfaceC500110Jcc interfaceC500110Jcc3 = this.c;
                            if (interfaceC500110Jcc3 != null) {
                                C1434690nKS.LIZIZ(this.b.r.getCurrentEffect());
                                C701060RVd c701060RVd = (C701060RVd) interfaceC500110Jcc3;
                                c701060RVd.LIZ.LIZJ(c701060RVd.LIZIZ);
                            }
                            if (Intrinsics.areEqual("livestreaming", this.b.p)) {
                                String name = this.b.n.getClass().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "VideoRecordNewActivity", false, 2, (Object) null) && (c0gx3 = this.a) != null) {
                                    c0gx3.LJJLIL(this.b.u);
                                }
                            }
                        }
                    }

                    {
                        this.c = interfaceC500110Jcc;
                        InterfaceC699510RPe uiService = C2268221DjV.LIZ().getUiService();
                        AppCompatActivity appCompatActivity3 = this.b.n;
                        uiService.getClass();
                        this.a = C701050RVc.LIZ(appCompatActivity3);
                    }
                });
                c1825270xUQLIZ.nF(new AObjectS154S0100000_16(interfaceC500110Jcc, 30));
                c1825270xUQLIZ.LIZLLL(new C0RSA() { // from class: X.0RVW
                    @Override // X.C0RSA
                    public final void LIZ(C700320RSh session) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(session, "session");
                        IStickerService.FaceSticker faceSticker = null;
                        liveStickerModule.w = null;
                        InterfaceC500110Jcc interfaceC500110Jcc2 = interfaceC500110Jcc;
                        if (interfaceC500110Jcc2 != null) {
                            IStickerService.FaceSticker faceStickerLIZIZ = C1434690nKS.LIZIZ(session.LIZ);
                            if (faceStickerLIZIZ != null) {
                                Bundle bundle = session.LJ;
                                if (bundle != null) {
                                    z = bundle.getBoolean("is_video_used_sticker");
                                } else {
                                    z = false;
                                }
                                faceStickerLIZIZ.isVideoUsedSticker = z;
                                faceSticker = faceStickerLIZIZ;
                            }
                            ((C701060RVd) interfaceC500110Jcc2).LIZ.LIZLLL(C1434670nKQ.LIZ(faceSticker));
                        }
                    }

                    @Override // X.C0RSA
                    public final void LIZIZ(C700330RSi session) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(session, "session");
                        liveStickerModule.w = session.LIZ;
                        C703000Rb5 c703000Rb5 = C703000Rb5.LIZLLL;
                        Effect effect = c703000Rb5.LIZIZ;
                        if (effect != null && !Intrinsics.areEqual(effect.getEffectId(), session.LIZ.getEffectId()) && !Intrinsics.areEqual(effect.getId(), session.LIZ.getId())) {
                            c703000Rb5.LIZIZ = session.LIZ;
                        }
                        IStickerService.FaceSticker faceStickerLIZIZ = C1434690nKS.LIZIZ(session.LIZ);
                        if (faceStickerLIZIZ != null) {
                            InterfaceC500110Jcc interfaceC500110Jcc2 = interfaceC500110Jcc;
                            Bundle bundle = session.LJ;
                            if (bundle != null) {
                                z = bundle.getBoolean("is_video_used_sticker");
                            } else {
                                z = false;
                            }
                            faceStickerLIZIZ.isVideoUsedSticker = z;
                            if (interfaceC500110Jcc2 != null) {
                                ((C701060RVd) interfaceC500110Jcc2).LIZ.LIZIZ(C1434670nKQ.LIZ(faceStickerLIZIZ));
                            }
                        }
                    }
                });
                liveStickerModule.D(c1825270xUQLIZ);
            }
            LiveStickerModule liveStickerModule2 = this.liveStickerModule;
            Intrinsics.checkNotNullParameter(liveStickerModule2, "<this>");
            C0ROC c0roc = liveStickerModule2.l;
            if (c0roc != null) {
                c0roc.show();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void addStickersWithModel(AppCompatActivity appCompatActivity, FrameLayout frameLayout, List<Effect> effects, boolean z, boolean z2, String str) {
        initLiveModuleIfNeeded(appCompatActivity, str);
        LiveStickerModule liveStickerModule = this.liveStickerModule;
        liveStickerModule.getClass();
        Intrinsics.checkNotNullParameter(effects, "effects");
        if (!effects.isEmpty()) {
            C700060RRh.LJFF(liveStickerModule, effects, z, z2, null, 0, null, null, false, null, null, 16376);
        }
    }
}
