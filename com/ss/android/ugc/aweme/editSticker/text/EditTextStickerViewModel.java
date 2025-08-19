package com.ss.android.ugc.aweme.editSticker.text;

import X.C1FYK;
import X.C694510R5y;
import X.C726660SVp;
import X.C744010T0i;
import X.C744030T0k;
import X.C744130T0u;
import X.InterfaceC699930RQu;
import X.InterfaceC741650SwK;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditTextStickerViewModel extends JediViewModel<EditTextStickerViewState> implements InterfaceC741650SwK {
    public static final /* synthetic */ int h = 0;
    public boolean a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy((EditTextStickerViewModel$alphaVisible$2) new Function0<MutableLiveData<Pair<? extends Float, ? extends Boolean>>>() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditTextStickerViewModel$alphaVisible$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Pair<? extends Float, ? extends Boolean>> invoke() {
            return new MutableLiveData<>();
        }
    });
    public final List<C744010T0i> c = new ArrayList();
    public final boolean d = true;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(34));
    public final C694510R5y<Unit> f = new C694510R5y<>();
    public final C694510R5y<Pair<Boolean, Boolean>> g = new C694510R5y<>();

    public final int Yk1() {
        return ((ArrayList) this.c).size();
    }

    public EditTextStickerViewModel() {
        new C694510R5y();
    }

    public final boolean LJJIJLIJ() {
        setState(AFLambdaS373S0000000_17.get$arr$(5));
        Iterator it = ((ArrayList) this.c).iterator();
        boolean z = false;
        while (it.hasNext()) {
            C744010T0i c744010T0i = (C744010T0i) it.next();
            C744130T0u c744130T0u = c744010T0i.d;
            boolean z2 = c744010T0i.r.LJIIIIZZ;
            c744130T0u.LJI = z2;
            if (z2) {
                c744010T0i.setShowHelpBox(false);
                z = true;
            }
        }
        return z;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditTextStickerViewState(false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, null, null);
    }

    public final int Zk1() {
        if (((ArrayList) this.c).isEmpty()) {
            return 0;
        }
        int size = this.c.size();
        int size2 = 0;
        for (int i = 0; i < size; i++) {
            List<TextStickerTextWrap> textWrapList = ((C744030T0k) ((ArrayList) this.c).get(i)).getTextWrapList();
            Intrinsics.checkNotNullExpressionValue(textWrapList, "getTextWrapList(...)");
            for (TextStickerTextWrap textStickerTextWrap : textWrapList) {
                if (textStickerTextWrap != null) {
                    size2 += textStickerTextWrap.getStrPair().getSecond().size();
                }
            }
        }
        return size2;
    }

    public final boolean al1(C1FYK detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerView->onMove: x: ");
        sb.append(detector.LJIIIZ.x);
        sb.append(", y: ");
        sb.append(detector.LJIIIZ.y);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        if (!this.d) {
            return false;
        }
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            if (((C744010T0i) it.next()).LJIJJLI(detector)) {
                setState(AFLambdaS373S0000000_17.get$arr$(6));
                return true;
            }
        }
        return false;
    }

    public final boolean bl1(ScaleGestureDetector scaleFactor) {
        Intrinsics.checkNotNullParameter(scaleFactor, "scaleFactor");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerView->onScaleBegin: x: ");
        sb.append(scaleFactor.getFocusX());
        sb.append(", y: ");
        sb.append(scaleFactor.getFocusY());
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        if (!this.d) {
            return false;
        }
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            C744010T0i c744010T0i = (C744010T0i) it.next();
            if (c744010T0i.LJJIIJ(scaleFactor)) {
                setState(new ALambdaS901S0100000_17(c744010T0i, 58));
                return true;
            }
        }
        return false;
    }

    public final boolean cl1(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerView->onUp: x: ");
        sb.append(event.getX());
        sb.append(", y: ");
        sb.append(event.getY());
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        if (!this.d) {
            return false;
        }
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            if (((C744010T0i) it.next()).LJJIIJZLJL(event)) {
                setState(AFLambdaS373S0000000_17.get$arr$(7));
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC741650SwK
    public final boolean sP(RectF videoRect, InfoStickerModel infoStickerModel) {
        Intrinsics.checkNotNullParameter(videoRect, "videoRect");
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            PointF[] anglePointList = ((C744010T0i) it.next()).getAnglePointList();
            if (anglePointList != null && anglePointList.length != 0) {
                RectF rectFLIZJ = C726660SVp.LIZJ(anglePointList);
                Intrinsics.checkNotNullExpressionValue(rectFLIZJ, "getMinRect(...)");
                if (rectFLIZJ.top < videoRect.top || rectFLIZJ.bottom > videoRect.bottom) {
                    return true;
                }
            }
        }
        return false;
    }
}
