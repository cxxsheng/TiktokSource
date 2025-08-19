package kotlin.jvm.internal;

import X.C1339190kqQ;
import X.C13K7;
import X.C1428350nAE;
import X.C1EE1;
import X.C2211381Ba1;
import X.C2277361DyF;
import X.C2277871Dz4;
import X.C2277931DzA;
import X.C2281911EDi;
import X.C928470a9y;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.ss.android.ugc.aweme.apibean.MusicChartListResponse;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailViewModel;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartManager;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class ALambdaS58S2100000_49 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS58S2100000_49 aLambdaS58S2100000_49, Object obj) {
        boolean z;
        String prompt;
        Throwable th = (Throwable) obj;
        FormatUtil.LJIIZILJ("resume失败");
        ((C2277871Dz4) aLambdaS58S2100000_49.l2).LIZIZ.LJFF();
        C2277931DzA c2277931DzA = ((C2277871Dz4) aLambdaS58S2100000_49.l2).LIZJ.c;
        if (c2277931DzA != null && C2277361DyF.LIZ(c2277931DzA)) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            String str2 = aLambdaS58S2100000_49.s1;
            String str3 = aLambdaS58S2100000_49.s0;
            if (str3 == null) {
                str3 = "";
            }
            EventBusWrapper.post(new C928470a9y(str2, str3));
        }
        if (!(th instanceof ApiServerException) || (prompt = ((ApiServerException) th).getPrompt()) == null) {
            prompt = "";
        }
        if (prompt.length() != 0) {
            ToastUtil.centerToast(prompt);
        }
        FormatLiveLogServiceLogic formatLiveLogServiceLogic = ((C2277871Dz4) aLambdaS58S2100000_49.l2).LJ;
        if (formatLiveLogServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/format/avatar_live/resume");
            Intrinsics.checkNotNull(th);
            linkedHashMap.put("error_code", String.valueOf(C1428350nAE.LIZ(th)));
            String message = th.getMessage();
            if (message != null) {
                str = message;
            }
            linkedHashMap.put(PushMessageHelper.ERROR_MESSAGE, str);
            linkedHashMap.put("status", "0");
            formatLiveLogServiceLogic.LJIJI("format_live_tech_request_common_fail", linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS58S2100000_49 aLambdaS58S2100000_49, Object obj) {
        Music music;
        Music musicLIZIZ;
        String string;
        Music musicLIZIZ2;
        Integer numLIZ;
        Integer numLIZJ;
        MusicChartListResponse musicChartListResponse = (MusicChartListResponse) obj;
        MusicChartDetailViewModel musicChartDetailViewModel = (MusicChartDetailViewModel) aLambdaS58S2100000_49.l2;
        if (musicChartDetailViewModel.b == null) {
            musicChartDetailViewModel.b = new C2211381Ba1(aLambdaS58S2100000_49.s0);
        }
        C2211381Ba1 c2211381Ba1 = ((MusicChartDetailViewModel) aLambdaS58S2100000_49.l2).b;
        if (c2211381Ba1 != null) {
            c2211381Ba1.LIZIZ = musicChartListResponse.getVersion();
        }
        LinkedHashMap<String, C1339190kqQ> linkedHashMap = new LinkedHashMap<>();
        MusicChartDetailViewModel musicChartDetailViewModel2 = (MusicChartDetailViewModel) aLambdaS58S2100000_49.l2;
        List<C13K7> listLJJLIIIJLJLI = musicChartListResponse.LJJLIIIJLJLI();
        String string2 = null;
        if (listLJJLIIIJLJLI != null) {
            for (C13K7 c13k7 : listLJJLIIIJLJLI) {
                C1EE1 c1ee1LIZIZ = c13k7.LIZIZ();
                if (c1ee1LIZIZ != null) {
                    c1ee1LIZIZ.LIZLLL(Integer.valueOf(linkedHashMap.size() + 1));
                }
                C1EE1 c1ee1LIZIZ2 = c13k7.LIZIZ();
                if (c1ee1LIZIZ2 != null && (musicLIZIZ = c1ee1LIZIZ2.LIZIZ()) != null && (string = Long.valueOf(musicLIZIZ.getId()).toString()) != null) {
                    musicChartDetailViewModel2.getClass();
                    C1EE1 c1ee1LIZIZ3 = c13k7.LIZIZ();
                    if (c1ee1LIZIZ3 != null) {
                        musicLIZIZ2 = c1ee1LIZIZ3.LIZIZ();
                    } else {
                        musicLIZIZ2 = null;
                    }
                    C1EE1 c1ee1LIZIZ4 = c13k7.LIZIZ();
                    if (c1ee1LIZIZ4 != null) {
                        numLIZ = c1ee1LIZIZ4.LIZ();
                    } else {
                        numLIZ = null;
                    }
                    C1EE1 c1ee1LIZIZ5 = c13k7.LIZIZ();
                    if (c1ee1LIZIZ5 != null) {
                        numLIZJ = c1ee1LIZIZ5.LIZJ();
                    } else {
                        numLIZJ = null;
                    }
                    linkedHashMap.put(string, new C1339190kqQ(musicLIZIZ2, numLIZ, numLIZJ, false, 8));
                }
            }
        }
        MusicChartManager musicChartManager = MusicChartManager.LIZ;
        String sessionId = aLambdaS58S2100000_49.s1;
        synchronized (musicChartManager) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            C2281911EDi c2281911EDi = (C2281911EDi) MusicChartManager.LJI().get(sessionId);
            if (c2281911EDi != null) {
                c2281911EDi.LJ(linkedHashMap);
            }
        }
        C1339190kqQ c1339190kqQ = (C1339190kqQ) ((MusicChartDetailViewModel) aLambdaS58S2100000_49.l2).l.getValue();
        if (c1339190kqQ != null && (music = c1339190kqQ.LIZ) != null) {
            string2 = Long.valueOf(music.getId()).toString();
        }
        C1339190kqQ c1339190kqQ2 = linkedHashMap.get(string2);
        if (c1339190kqQ2 != null) {
            ((MusicChartDetailViewModel) aLambdaS58S2100000_49.l2).k.postValue(c1339190kqQ2);
        }
        MusicChartDetailViewModel musicChartDetailViewModel3 = (MusicChartDetailViewModel) aLambdaS58S2100000_49.l2;
        musicChartDetailViewModel3.c.setValue(linkedHashMap);
        musicChartDetailViewModel3.al1();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S2100000_49(MusicChartDetailViewModel musicChartDetailViewModel, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = musicChartDetailViewModel;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S2100000_49(C2277871Dz4 c2277871Dz4, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c2277871Dz4;
        this.s1 = str;
        this.s0 = str2;
    }
}
