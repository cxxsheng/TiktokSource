package com.ss.android.ugc.aweme.template;

import X.AbstractC423170Gbo;
import X.C0RK7;
import X.C1297070jkU;
import X.C2317371Fga;
import X.C2318591FiY;
import X.C423010GbY;
import X.C423120Gbj;
import X.C423130Gbk;
import X.C424470Gdu;
import X.C432570Gqy;
import X.C432630Gr4;
import X.C432830GrO;
import X.C433100Grp;
import X.InterfaceC432580Gqz;
import Y.AFunctionS443S0100000_9;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEEffectUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvApi;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.SingleMvDetailFragment;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.mvtemplate.ImuseTemplateEntranceService;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvServiceImpl;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import io.reactivex.Observable;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ToolsTemplateServiceImpl implements IToolsTemplateService {
    public static volatile ToolsTemplateServiceImpl LIZLLL;
    public final String LIZ = C432630Gr4.LIZ(true);
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(641));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(642));

    public static ToolsTemplateServiceImpl LIZIZ() {
        if (LIZLLL == null) {
            synchronized (ToolsTemplateServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new ToolsTemplateServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public final int getCurrentDetailItemPosition() {
        return C432830GrO.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public final boolean isForceUseNLETemplate() {
        return C424470Gdu.LIZ();
    }

    public static IToolsTemplateService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IToolsTemplateService.class, false);
        if (serviceFromMap != null) {
            return (IToolsTemplateService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public final boolean getCachedTemplateCollectStatus(long j) {
        Boolean bool;
        LongSparseArray<Boolean> longSparseArray = C433100Grp.LIZIZ;
        if (longSparseArray != null && (bool = longSparseArray.get(j)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public final boolean hideChooseTemplateScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        InterfaceC432580Gqz interfaceC432580Gqz = (InterfaceC432580Gqz) diContainer.LJIILIIL(null, InterfaceC432580Gqz.class);
        if (interfaceC432580Gqz != null) {
            return interfaceC432580Gqz.uf();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public final void showChooseTemplateScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        InterfaceC432580Gqz interfaceC432580Gqz = (InterfaceC432580Gqz) diContainer.LJIILIIL(null, InterfaceC432580Gqz.class);
        if (interfaceC432580Gqz != null) {
            interfaceC432580Gqz.GR();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public final boolean checkEnableMusicBeatTemplateAnchorShow(String authorUid) {
        Intrinsics.checkNotNullParameter(authorUid, "authorUid");
        if (ABManager.getInstance().getIntValue(true, "music_beat_template_anchor_show_strategy", 31744, 0) != 0 && CreativeLoginDSLKt.LJFF() && !Intrinsics.areEqual(authorUid, C2317371Fga.LJIJI.getCurrentUserID())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public final boolean checkMusicBeatTemplateAnchorFeatureBits(String str) {
        Object objCreateFailure;
        String strOptString;
        if (str != null && str.length() > 0 && 1 != 0) {
            try {
                strOptString = new JSONObject(str).optString("nle_summary");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.mus91", "feabit7fil", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (strOptString != null) {
                JSONArray jSONArrayOptJSONArray = new JSONObject(strOptString).optJSONArray("featurebits");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList bits = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        Intrinsics.checkNotNull(jSONArrayOptJSONArray.get(i), "null cannot be cast to non-null type kotlin.Int");
                        bits.add(Long.valueOf(((Integer) r1).intValue()));
                    }
                    if (!bits.isEmpty()) {
                        int i2 = C432570Gqy.LIZ;
                        Intrinsics.checkNotNullParameter(bits, "bits");
                        return NLETemplateJNI.NLETemplateModel_canSupportFeatureBits(bits);
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ToolsLogUtil.e(C0RK7.LIZIZ, "MusicBeatTemplateAnchor_", "featureBitsFilter[] fail, " + thM1869exceptionOrNullimpl);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public final Observable<C423120Gbj> collectTemplate(final long j, int i, final int i2) {
        Observable map = ((MvApi) this.LIZIZ.getValue()).collectTemplate(j, i, i2).map(new AFunctionS443S0100000_9(new Function1<C423120Gbj, C423120Gbj>() { // from class: com.ss.android.ugc.aweme.template.ToolsTemplateServiceImpl.collectTemplate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C423120Gbj invoke(C423120Gbj c423120Gbj) {
                C423120Gbj it = c423120Gbj;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.LIZJ() == 0) {
                    long j2 = j;
                    boolean z = true;
                    if (i2 != 1) {
                        z = false;
                    }
                    C433100Grp.LIZ(j2, z);
                }
                return it;
            }
        }, 14));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public final Object createMusicBeatTemplateAnchor(Object obj, ViewGroup parent, String eventType, Activity activity) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new MusicBeatTemplateAnchor(parent, activity, eventType);
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public final Observable<C423130Gbk> requestMergedCollectionTemplateList(int i, long j, int i2, Map<String, ? extends Object> map) {
        return ((MvApi) this.LIZIZ.getValue()).requestMergedCollectionTemplateList(this.LIZ, FamiliarVideoCutServiceImpl.LJIJJ().LJFF(), i, j, i2, (String) this.LIZJ.getValue(), TEEffectUtils.getEffectVersion(), C424470Gdu.LIZ(), map, C423010GbY.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public final Fragment createTemplateDetailFragment(NewMvItem feedItem, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        CameraComponentModel cameraComponentModel = new CameraComponentModel();
        ShortVideoContext shortVideoContext = new ShortVideoContext(cameraComponentModel);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        shortVideoContext.LJJJJZI(string);
        EditReportModel editReportModel = new EditReportModel();
        editReportModel.setShootWay("single_song");
        editReportModel.setContentType(feedItem.getContentType());
        editReportModel.setCreativeRecommendmobModel(C2318591FiY.LIZIZ());
        shortVideoContext.f12357Y = editReportModel;
        cameraComponentModel.I = shortVideoContext.F;
        C432630Gr4.LIZJ(new MvServiceImpl(shortVideoContext));
        Bundle bundle = new Bundle();
        bundle.putParcelable("new_mv_item", feedItem);
        bundle.putString("from_group_id", str2);
        bundle.putString("group_id", str);
        bundle.putString("creation_id", string);
        bundle.putString("music_id", str3);
        SingleMvDetailFragment singleMvDetailFragment = new SingleMvDetailFragment();
        singleMvDetailFragment.setArguments(bundle);
        return singleMvDetailFragment;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public final void startChooseMediaAlbumForCutsame(Activity activity, NewMvItem mvItem, Bundle bundle, Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mvItem, "mvItem");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        ImuseTemplateEntranceService.LIZLLL(activity, mvItem, bundle, function0, function2);
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public final void routerMvDetailActivity(Context context, Intent intent, List<NewMvItem> list, int i, AbstractC423170Gbo abstractC423170Gbo, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(list, "list");
        C432830GrO.LIZJ(new ArrayList(list));
        if (abstractC423170Gbo != null) {
            C432830GrO.LIZ = new SoftReference<>(abstractC423170Gbo);
        }
        intent.putExtra("key_position", i);
        intent.putExtra("restore", 0);
        CameraComponentModel cameraComponentModel = new CameraComponentModel();
        ShortVideoContext shortVideoContext = new ShortVideoContext(cameraComponentModel);
        shortVideoContext.LJJJJZI(UUID.randomUUID().toString());
        EditReportModel editReportModel = new EditReportModel();
        editReportModel.setShootWay(intent.getStringExtra("shoot_way"));
        editReportModel.setContentType(intent.getStringExtra("content_type"));
        editReportModel.setContentSource(intent.getStringExtra("content_source"));
        editReportModel.setCreativeRecommendmobModel(C2318591FiY.LIZIZ());
        shortVideoContext.f12357Y = editReportModel;
        cameraComponentModel.I = shortVideoContext.F;
        C432630Gr4.LIZJ(new MvServiceImpl(shortVideoContext));
        C1297070jkU.LIZ(context, intent, view);
    }
}
