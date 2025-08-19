package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.C2268221DjV;
import X.C680160QfL;
import X.C680170QfM;
import X.C764930Tsm;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC764940Tsn;
import Y.AConsumerS105S0100000_18;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.dsp.DspApiHelper;
import com.ss.android.ugc.aweme.dsp.settings.PublishLunaAnchorAutoBindSettings;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniThirdPartyShareData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorDataManager;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class InfiniMusicAnchorComponent extends LogicComponent<InterfaceC764940Tsn> implements InterfaceC680210QfQ, InterfaceC764940Tsn, InterfaceC1882870yzK {
    public static final C764930Tsm f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public static final Lazy<LRUCache<String, Boolean>> h;
    public final ObjectContainer a;
    public final InfiniMusicAnchorComponent b;
    public final C680160QfL c;
    public Disposable d;
    public final String e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RequestStage {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RequestStage[] $VALUES;
        public static final RequestStage AFTER_REQUEST;
        public static final RequestStage BEFORE_REQUEST;
        public final String logValue;

        public static EnumEntries<RequestStage> getEntries() {
            return $ENTRIES;
        }

        public final String getLogValue() {
            return this.logValue;
        }

        public static RequestStage[] values() {
            return (RequestStage[]) $VALUES.clone();
        }

        static {
            RequestStage requestStage = new RequestStage("BEFORE_REQUEST", 0, "before_request");
            BEFORE_REQUEST = requestStage;
            RequestStage requestStage2 = new RequestStage("AFTER_REQUEST", 1, "after_request");
            AFTER_REQUEST = requestStage2;
            RequestStage[] requestStageArr = {requestStage, requestStage2};
            $VALUES = requestStageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(requestStageArr);
        }

        public static RequestStage valueOf(String str) {
            return (RequestStage) Enum.valueOf(RequestStage.class, str);
        }

        public RequestStage(String str, int i, String str2) {
            this.logValue = str2;
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.e;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, g[2]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final boolean x0() {
        InfiniThirdPartyShareData thirdPartyShare;
        ShareContext shareContext;
        CreationData creationData = getCreationData();
        if (creationData != null && (thirdPartyShare = creationData.getThirdPartyShare()) != null && (shareContext = thirdPartyShare.getShareContext()) != null && shareContext.mState != null) {
            return true;
        }
        return false;
    }

    public final boolean z0() {
        C2268221DjV.LIZ().LJJIZ();
        return !AnchorDataManager.LIZ.LIZ(getCreationData(), 13006);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InfiniMusicPanelComponentApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniMusicPanelComponentApi.class, new ALambdaS902S0100000_18(this, 721));
        }
        if (this.a.LIZLLL(InfiniMusicPreloadApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniMusicPreloadApi.class, new ALambdaS902S0100000_18(this, 722));
        }
    }

    public final int s0() {
        Integer numValueOf;
        CommerceModel commerceModel;
        Anchor anchor;
        CreationData creationData = getCreationData();
        if (creationData != null && (commerceModel = creationData.getCommerceModel()) != null && (anchor = commerceModel.getAnchor()) != null) {
            numValueOf = Integer.valueOf(anchor.getType());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() != -1) {
            return numValueOf.intValue();
        }
        if (!z0()) {
            return -1;
        }
        return -2;
    }

    public final String u0() {
        InfiniThirdPartyShareData thirdPartyShare;
        ShareContext shareContext;
        String str;
        if (x0()) {
            CreationData creationData = getCreationData();
            if (creationData == null || (thirdPartyShare = creationData.getThirdPartyShare()) == null || (shareContext = thirdPartyShare.getShareContext()) == null || (str = shareContext.mClientKey) == null) {
                return "";
            }
            return str;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Tsm] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniMusicAnchorComponent.class, "musicPanelComponent", "getMusicPanelComponent()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniMusicAnchorComponent.class, "musicPreloadComponent", "getMusicPreloadComponent()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniMusicAnchorComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        f = new Object() { // from class: X.0Tsm
        };
        h = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(644));
    }

    public final void A0() {
        Anchor anchor;
        InfiniProjectData editorData;
        InfiniAudioModel audioData;
        Object objCreateFailure;
        CommerceModel commerceModel;
        if (!PublishLunaAnchorAutoBindSettings.INSTANCE.enable()) {
            return;
        }
        CreationData creationData = getCreationData();
        String musicId = null;
        if (creationData != null && (commerceModel = creationData.getCommerceModel()) != null) {
            anchor = commerceModel.getAnchor();
        } else {
            anchor = null;
        }
        if (anchor != null && anchor.getType() == 13006) {
            try {
                String content = anchor.getContent();
                if (content == null) {
                    content = "";
                }
                objCreateFailure = new JSONObject(content);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.mu.edi.pa.inf150", "ismuancautbi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            if (jSONObject != null && !jSONObject.optBoolean("is_auto_bind")) {
                return;
            }
        }
        CreationData creationData2 = getCreationData();
        if (creationData2 != null && (editorData = creationData2.getEditorData()) != null && (audioData = editorData.getAudioData()) != null) {
            musicId = audioData.getMusicId();
        }
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        CreativeMonitorExperiment.LJII("luna_star_anchor_request", new InfiniMusicAnchorComponent$logLunaStarAnchorRequest$1(RequestStage.BEFORE_REQUEST.getLogValue(), t0(currentUserID), s0(), u0(), musicId, null, null));
        if (currentUserID != null) {
            f.getClass();
            if (!Intrinsics.areEqual(h.getValue().map().get(currentUserID), Boolean.FALSE) && !z0() && !x0()) {
                if (musicId != null && musicId.length() != 0) {
                    this.d = DspApiHelper.createIDspApiHelperbyMonsterPlugin(false).getStarAnchorInfo(musicId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS143S1100000_18(this, musicId, 49), 68), new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(261), 68));
                    return;
                }
                C2268221DjV.LIZ().LJJIZ();
                AnchorDataManager anchorDataManager = AnchorDataManager.LIZ;
                if (!anchorDataManager.LIZJ(getCreationData(), AFLambdaS375S0000000_18.get$arr$(262))) {
                    return;
                }
                C2268221DjV.LIZ().LJJIZ();
                anchorDataManager.LIZIZ(getCreationData());
            }
        }
    }

    public InfiniMusicAnchorComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.e = "InfiniMusicAnchorComponent";
    }

    public static int t0(String str) {
        f.getClass();
        Boolean bool = h.getValue().map().get(str);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return 1;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return 0;
        }
        if (bool == null) {
            return -1;
        }
        throw new NoWhenBranchMatchedException();
    }
}
