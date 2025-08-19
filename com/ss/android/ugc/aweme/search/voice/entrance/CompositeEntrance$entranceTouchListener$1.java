package com.ss.android.ugc.aweme.search.voice.entrance;

import X.AbstractC1172890gWC;
import X.AbstractViewOnTouchListenerC1173270gWo;
import X.C1167410gNM;
import X.C1172920gWF;
import X.C1172960gWJ;
import X.C1173000gWN;
import X.C1173010gWO;
import X.C1191840h0l;
import X.C178800ff;
import X.C942103fU;
import X.InterfaceC1163310gGk;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.keyword.SearchEditTextViewModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.AiSugEntranceSupportKeyboardExp;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent;
import com.ss.android.ugc.aweme.search.voice.component.VosComponentImpl;
import com.ss.android.ugc.aweme.search.voice.constant.TouchModeEnum;
import com.ss.android.ugc.aweme.search.voice.constant.VosSignalEnum;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class CompositeEntrance$entranceTouchListener$1 extends AbstractViewOnTouchListenerC1173270gWo {
    public boolean i;
    public final Lazy j;
    public boolean k;
    public final /* synthetic */ C1172960gWJ l;

    public CompositeEntrance$entranceTouchListener$1(C1172960gWJ c1172960gWJ) {
        this.l = c1172960gWJ;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(c1172960gWJ, 1065));
    }

    public final boolean LIZIZ(MotionEvent motionEvent) {
        int right;
        int right2;
        C1172960gWJ c1172960gWJ = this.l;
        if (c1172960gWJ.LIZJ) {
            return true;
        }
        if (Intrinsics.areEqual(c1172960gWJ.LIZIZ, "gradient_bg")) {
            float x = motionEvent.getX();
            View entranceFakeLine = this.l.R().getEntranceFakeLine();
            if (entranceFakeLine != null) {
                right2 = entranceFakeLine.getRight();
            } else {
                right2 = 0;
            }
            if (x >= right2 + this.l.R().getLeft() && motionEvent.getX() <= this.l.R().getRight() && motionEvent.getY() >= this.l.R().getTop() && motionEvent.getY() <= this.l.R().getBottom() && !this.k) {
                return true;
            }
            return false;
        }
        float x2 = motionEvent.getX();
        View entranceLine = this.l.R().getEntranceLine();
        if (entranceLine != null) {
            right = entranceLine.getRight();
        } else {
            right = 0;
        }
        if (x2 >= right + this.l.R().getLeft() && motionEvent.getX() <= this.l.R().getRight() && motionEvent.getY() >= this.l.R().getTop() && motionEvent.getY() <= this.l.R().getBottom() && !this.k) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(android.view.MotionEvent r6) {
        /*
            r5 = this;
            X.0gWJ r0 = r5.l
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = "gradient_bg"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r4 = 0
            r3 = 1
            if (r0 != 0) goto L86
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchVoiceHotspotMinifyExp.LIZ
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == 0) goto L86
            X.0gWJ r0 = r5.l
            X.0gX3 r0 = r0.R()
            int r2 = r0.getLeft()
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r2 = r2 + r0
        L42:
            float r1 = r6.getX()
            float r0 = (float) r2
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L85
            float r1 = r6.getX()
            X.0gWJ r0 = r5.l
            X.0gX3 r0 = r0.R()
            int r0 = r0.getRight()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L85
            float r1 = r6.getY()
            X.0gWJ r0 = r5.l
            X.0gX3 r0 = r0.R()
            int r0 = r0.getTop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L85
            float r1 = r6.getY()
            X.0gWJ r0 = r5.l
            X.0gX3 r0 = r0.R()
            int r0 = r0.getBottom()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L85
            r4 = 1
        L85:
            return r4
        L86:
            X.0gWJ r0 = r5.l
            X.0gX3 r0 = r0.R()
            int r2 = r0.getLeft()
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.voice.entrance.CompositeEntrance$entranceTouchListener$1.LIZJ(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        String str;
        boolean z;
        JSONObject jSONObject;
        String str2;
        String str3;
        int iIntValue;
        int iIntValue2;
        Integer num;
        Integer num2;
        String authorId;
        String commentPanelIsOpened;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 6) {
                        return false;
                    }
                } else {
                    if (this.k || event.getAction() != 2) {
                        return false;
                    }
                    if (this.f == 0.0f && this.g == 0.0f) {
                        return false;
                    }
                    float fAbs = Math.abs(event.getRawX() - this.f);
                    float fAbs2 = Math.abs(event.getRawY() - this.g);
                    if ((fAbs * fAbs) + (fAbs2 * fAbs2) < ((Number) this.j.getValue()).intValue() * ((Number) this.j.getValue()).intValue()) {
                        return false;
                    }
                    this.k = true;
                    return false;
                }
            }
            if (LIZIZ(event)) {
                AbsVosComponent absVosComponent = this.l.LIZ.LIZ;
                String value = ((SearchEditTextViewModel) ViewModelProviders.of(absVosComponent.a.LIZ).get(SearchEditTextViewModel.class)).Yk1().getValue();
                ISearchAiService iSearchAiServiceLIZ = C1191840h0l.LIZ();
                if (iSearchAiServiceLIZ != null) {
                    iSearchAiServiceLIZ.LIZLLL(absVosComponent.getEnterFrom(), absVosComponent.LIZJ(), absVosComponent.LJIIIIZZ(), value);
                }
                String strLJIIIIZZ = absVosComponent.LJIIIIZZ();
                int iHashCode = strLJIIIIZZ.hashCode();
                if (iHashCode != -2086032777) {
                    if (iHashCode != 421132025) {
                        if (iHashCode == 2098249727 && strLJIIIIZZ.equals("middle_page_sug")) {
                            str = "middle_page_sug_ai_icon";
                        }
                    } else {
                        strLJIIIIZZ.equals("middle_page");
                    }
                    str = "middle_page_ai_icon";
                } else if (strLJIIIIZZ.equals("result_page_sug")) {
                    str = "result_page_sug_ai_icon";
                } else {
                    str = "middle_page_ai_icon";
                }
                Integer value2 = absVosComponent.LIZLLL().yl1().getValue();
                if (value2 != null && value2.intValue() == 2 && absVosComponent.c == 0) {
                    absVosComponent.a.LIZ().Fo(false, false);
                }
                InterfaceC1163310gGk interfaceC1163310gGkLJ = absVosComponent.LJ();
                if (interfaceC1163310gGkLJ != null) {
                    interfaceC1163310gGkLJ.RL("open_ai_activity");
                }
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", str);
                bundle.putString("group_id", absVosComponent.LIZJ());
                if (value != null && value.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    bundle.putString("input_keyword", value);
                    bundle.putString("enter_method", "ai_sug_bring");
                    if (((Boolean) AiSugEntranceSupportKeyboardExp.LIZ.getValue()).booleanValue()) {
                        bundle.putBoolean("auto_open_keyboard", true);
                    }
                } else {
                    boolean z2 = C178800ff.LIZ;
                    if (C942103fU.LIZ && C178800ff.LIZ) {
                        bundle.putInt("input_mode", 0);
                        bundle.putBoolean("auto_open_keyboard", true);
                    }
                }
                if (C1173010gWO.LIZ) {
                    C1173000gWN c1173000gWN = new Object() { // from class: X.0gWN
                    };
                    SearchResultParam searchResultParamLJJ = absVosComponent.a.LIZ().LJJ();
                    c1173000gWN.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (searchResultParamLJJ != null) {
                        try {
                            String strLIZ = VideoInfoExtraHelper.LIZ(searchResultParamLJJ.getSearchEnterParam());
                            if (strLIZ != null) {
                                jSONObject = new JSONObject(strLIZ);
                            } else {
                                jSONObject = null;
                            }
                            if (jSONObject != null) {
                                try {
                                    Object obj = jSONObject.get("content_type");
                                    if (!(obj instanceof String)) {
                                        obj = null;
                                    }
                                    str2 = (String) obj;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.mas2.SearchMaskEventUtil", "gmasseap", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                if (str2 == null) {
                                    str2 = "";
                                }
                                linkedHashMap.put("content_type", str2);
                                Lazy lazy = VideoInfoExtraHelper.LIZ;
                                try {
                                    Object obj2 = jSONObject.get("author_id");
                                    if (!(obj2 instanceof String)) {
                                        obj2 = null;
                                    }
                                    str3 = (String) obj2;
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.ai.mas2.SearchMaskEventUtil", "gmasseap", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                if (str3 == null) {
                                    str3 = "";
                                }
                                linkedHashMap.put("author_id", str3);
                                Lazy lazy2 = VideoInfoExtraHelper.LIZ;
                                try {
                                    Object obj3 = jSONObject.get("duration");
                                    if (!(obj3 instanceof Integer)) {
                                        obj3 = null;
                                    }
                                    num2 = (Integer) obj3;
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.sea.ai.mas2.SearchMaskEventUtil", "gmasseap", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                if (num2 == null) {
                                    iIntValue = 0;
                                } else {
                                    iIntValue = num2.intValue();
                                }
                                linkedHashMap.put("duration", String.valueOf(iIntValue));
                                Lazy lazy3 = VideoInfoExtraHelper.LIZ;
                                try {
                                    Object obj4 = jSONObject.get("feed_duration");
                                    if (!(obj4 instanceof Integer)) {
                                        obj4 = null;
                                    }
                                    num = (Integer) obj4;
                                } catch (Throwable th4) {
                                    CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.sea.ai.mas2.SearchMaskEventUtil", "gmasseap", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                if (num == null) {
                                    iIntValue2 = 0;
                                } else {
                                    iIntValue2 = num.intValue();
                                }
                                linkedHashMap.put("feed_duration", String.valueOf(iIntValue2));
                            }
                            CharSequence charSequence = (CharSequence) linkedHashMap.get("author_id");
                            if (charSequence == null || charSequence.length() == 0) {
                                SearchEnterParam searchEnterParam = searchResultParamLJJ.getSearchEnterParam();
                                if (searchEnterParam == null || (authorId = searchEnterParam.getAuthorId()) == null) {
                                    authorId = "";
                                }
                                linkedHashMap.put("author_id", authorId);
                            }
                            SearchEnterParam searchEnterParam2 = searchResultParamLJJ.getSearchEnterParam();
                            if (searchEnterParam2 == null || (commentPanelIsOpened = searchEnterParam2.getCommentPanelIsOpened()) == null) {
                                commentPanelIsOpened = "";
                            }
                            linkedHashMap.put("comment_panel_is_opened", commentPanelIsOpened);
                            SearchEnterParam searchEnterParam3 = searchResultParamLJJ.getSearchEnterParam();
                            if (searchEnterParam3 != null) {
                                linkedHashMap.put("feed_total_play_duration", String.valueOf(C1167410gNM.LIZIZ(searchEnterParam3)));
                            }
                        } catch (Throwable th5) {
                            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.sea.ai.mas2.SearchMaskEventUtil", "gmasseap", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th5));
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        bundle.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(absVosComponent.a.LIZ, "//search/aigc");
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
                return true;
            }
            boolean zLIZJ = LIZJ(event);
            if (this.l.LIZ.LJIIJJI().p && this.i) {
                if (this.c && zLIZJ) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
                    AbstractC1172890gWC abstractC1172890gWC = this.l.LIZ;
                    QmiHandler.removeCallbacks2(abstractC1172890gWC.LIZLLL, abstractC1172890gWC.LJ);
                    if (0 <= jCurrentTimeMillis && jCurrentTimeMillis <= this.l.LIZ.LJI) {
                        this.l.LIZJ().el1(TouchModeEnum.CLICK);
                        C1172920gWF.LIZ(this.l.LIZJ().x, VosSignalEnum.CLICK_ENTRANCE);
                        ((VosComponentImpl) this.l.LIZ.LIZ).LJJ(null, false);
                    } else {
                        this.l.LIZ.LJ.run();
                        C1172920gWF.LIZ(this.l.LIZJ().x, VosSignalEnum.TOUCH_FINISH);
                    }
                } else {
                    AbstractC1172890gWC abstractC1172890gWC2 = this.l.LIZ;
                    QmiHandler.removeCallbacks2(abstractC1172890gWC2.LIZLLL, abstractC1172890gWC2.LJ);
                    C1172920gWF.LIZ(this.l.LIZJ().x, VosSignalEnum.TOUCH_UP);
                }
            }
            this.b = System.currentTimeMillis();
            this.f = 0.0f;
            this.g = 0.0f;
            this.k = false;
            return zLIZJ;
        }
        this.f = event.getRawX();
        this.g = event.getRawY();
        if (LIZJ(event)) {
            if (LIZIZ(event)) {
                this.i = false;
                this.l.LIZ.LJIIJJI = false;
                return true;
            }
            VosViewModel vosViewModelLIZJ = this.l.LIZJ();
            vosViewModelLIZJ.getClass();
            vosViewModelLIZJ.G = "input_method_right_corner";
            if (this.l.LIZ.LIZIZ(null, false) && LIZ()) {
                this.i = true;
                C1172960gWJ c1172960gWJ = this.l;
                c1172960gWJ.LIZ.LJIIJJI = true;
                C1172920gWF.LIZ(c1172960gWJ.LIZJ().x, VosSignalEnum.TOUCH_DOWN);
                this.h = System.currentTimeMillis();
                AbstractC1172890gWC abstractC1172890gWC3 = this.l.LIZ;
                abstractC1172890gWC3.LIZLLL.postDelayed(abstractC1172890gWC3.LJ, abstractC1172890gWC3.LJI);
                return true;
            }
            this.i = false;
            this.l.LIZ.LJIIJJI = false;
            return true;
        }
        this.i = false;
        this.l.LIZ.LJIIJJI = false;
        return false;
    }
}
