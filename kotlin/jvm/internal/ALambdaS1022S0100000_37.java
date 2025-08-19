package kotlin.jvm.internal;

import X.C680160QfL;
import X.C722780SGr;
import X.InterfaceC1125430fHe;
import X.InterfaceC725620SRp;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.view.FrameHorizontalScrollView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerUIComponent;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniMusicBeatLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniPublishMusicBeatLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ALambdaS1022S0100000_37 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1022S0100000_37(FrameHorizontalScrollView frameHorizontalScrollView, int i) {
        super(3);
        this.$t = i;
        this.l0 = frameHorizontalScrollView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1022S0100000_37(Function2 function2, Function2<? super Boolean, ? super JSONObject, Unit> function22) {
        super(3);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1022S0100000_37(VBridgeContext vBridgeContext, int i) {
        super(3);
        this.$t = i;
        this.l0 = vBridgeContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1022S0100000_37(ChapterPlayerUIComponent chapterPlayerUIComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = chapterPlayerUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1022S0100000_37(InfiniMusicBeatLogicComponent infiniMusicBeatLogicComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniMusicBeatLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1022S0100000_37(InfiniPublishMusicBeatLogicComponent infiniPublishMusicBeatLogicComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniPublishMusicBeatLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1022S0100000_37 aLambdaS1022S0100000_37, Object obj, Object obj2, Object obj3) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final JSONObject json = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(json, "json");
        final Function2 function2 = (Function2) aLambdaS1022S0100000_37.l0;
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.util.GameDetailLynxImagePreloadOpt$preloadIcon$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Function2<Boolean, JSONObject, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.valueOf(zBooleanValue), json);
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1022S0100000_37 aLambdaS1022S0100000_37, Object obj, Object obj2, Object obj3) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intrinsics.checkNotNullParameter((String[]) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((String[]) obj3, "<unused var>");
        if (!zBooleanValue) {
            VBridgeContext vBridgeContext = (VBridgeContext) aLambdaS1022S0100000_37.l0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", -3);
            jSONObject.put("msg", "no permission WRITE_EXTERNAL_STORAGE");
            vBridgeContext.callBackResult(jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1022S0100000_37 aLambdaS1022S0100000_37, Object obj, Object obj2, Object obj3) {
        String path = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        long jLongValue = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter(path, "path");
        VideoFrameCache videoFrameCache = ((FrameHorizontalScrollView) aLambdaS1022S0100000_37.l0).e;
        if (videoFrameCache != null) {
            return videoFrameCache.LJFF(iIntValue, jLongValue, path);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1022S0100000_37 aLambdaS1022S0100000_37, Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        int iIntValue = ((Number) obj2).intValue();
        long jLongValue2 = ((Number) obj3).longValue();
        ChapterPlayerUIComponent chapterPlayerUIComponent = (ChapterPlayerUIComponent) aLambdaS1022S0100000_37.l0;
        ((InterfaceC1125430fHe) chapterPlayerUIComponent.f.getValue(chapterPlayerUIComponent, ChapterPlayerUIComponent.n[4])).pw0(iIntValue, jLongValue, jLongValue2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1022S0100000_37 aLambdaS1022S0100000_37, Object obj, Object obj2, Object obj3) {
        AVMusic aVMusic = (AVMusic) obj;
        InfiniMusicPlayInfo infiniMusicPlayInfo = (InfiniMusicPlayInfo) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApiX0 = ((InfiniMusicBeatLogicComponent) aLambdaS1022S0100000_37.l0).x0();
        if (infiniMusicPanelComponentApiX0 != null) {
            infiniMusicPanelComponentApiX0.xV(aVMusic, C722780SGr.LIZ, infiniMusicPlayInfo);
        }
        if (zBooleanValue) {
            if (EnableEditKitAudio.LIZ()) {
                InterfaceC725620SRp interfaceC725620SRpT0 = ((InfiniMusicBeatLogicComponent) aLambdaS1022S0100000_37.l0).t0();
                if (interfaceC725620SRpT0 != null) {
                    interfaceC725620SRpT0.Ox0(true, true);
                }
            } else {
                InfiniMusicPanelComponentApi infiniMusicPanelComponentApiX02 = ((InfiniMusicBeatLogicComponent) aLambdaS1022S0100000_37.l0).x0();
                if (infiniMusicPanelComponentApiX02 != null) {
                    infiniMusicPanelComponentApiX02.Mn(true, true);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1022S0100000_37 aLambdaS1022S0100000_37, Object obj, Object obj2, Object obj3) {
        AVMusic aVMusic = (AVMusic) obj;
        InfiniMusicPlayInfo infiniMusicPlayInfo = (InfiniMusicPlayInfo) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        InfiniPublishMusicBeatLogicComponent infiniPublishMusicBeatLogicComponent = (InfiniPublishMusicBeatLogicComponent) aLambdaS1022S0100000_37.l0;
        C680160QfL c680160QfL = infiniPublishMusicBeatLogicComponent.f;
        KProperty<?>[] kPropertyArr = InfiniPublishMusicBeatLogicComponent.p;
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApi = (InfiniMusicPanelComponentApi) c680160QfL.getValue(infiniPublishMusicBeatLogicComponent, kPropertyArr[3]);
        if (infiniMusicPanelComponentApi != null) {
            infiniMusicPanelComponentApi.xV(aVMusic, C722780SGr.LIZ, infiniMusicPlayInfo);
        }
        if (zBooleanValue) {
            InfiniPublishMusicBeatLogicComponent infiniPublishMusicBeatLogicComponent2 = (InfiniPublishMusicBeatLogicComponent) aLambdaS1022S0100000_37.l0;
            InfiniMusicPanelComponentApi infiniMusicPanelComponentApi2 = (InfiniMusicPanelComponentApi) infiniPublishMusicBeatLogicComponent2.f.getValue(infiniPublishMusicBeatLogicComponent2, kPropertyArr[3]);
            if (infiniMusicPanelComponentApi2 != null) {
                infiniMusicPanelComponentApi2.Mn(true, true);
            }
        }
        return Unit.INSTANCE;
    }
}
