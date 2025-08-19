package com.ss.android.ugc.aweme.tools.infini.erase.ui;

import X.C1375960lnj;
import X.C1375970lnk;
import X.C1376170lo4;
import X.C1376260loD;
import X.C1376270loE;
import X.C1376280loF;
import X.C1376300loH;
import X.C556170Lkq;
import X.InterfaceC1376210lo8;
import Y.AComparatorS78S0000000_25;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.RegionIterator;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class AIEraseTouchView extends View {
    public static final /* synthetic */ int V1 = 0;
    public float A;
    public boolean B;
    public final Lazy C;
    public int C1;
    public float D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Path H;
    public final float[] H0;
    public float[] H1;
    public final Path I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13329J;
    public final Lazy K;
    public final Lazy L;
    public final PointF L0;
    public final Lazy L1;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f13330O;
    public final float P;
    public final Lazy P0;
    public VelocityTracker P1;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public InterfaceC1376210lo8 T1;
    public boolean U;
    public final Lazy V;
    public final Preview V0;
    public final Lazy W;
    public Bitmap a;
    public long b;
    public final C1376280loF b1;
    public int c;
    public int d;
    public int e;
    public float f;
    public long g;
    public final C1376260loD g1;
    public float h;
    public boolean i;
    public final Paint j;
    public final List<C1376300loH> k;
    public final Selected l;

    /* renamed from: m, reason: collision with root package name */
    public List<C1376270loE> f13331m;
    public Region n;
    public Pair<? extends Matrix, ? extends Matrix> o;
    public Size p;
    public AIEraseZoomView p1;
    public long q;
    public final SecureRandom r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13332t;
    public boolean u;
    public final Lazy u1;
    public boolean v;
    public final Lazy v1;
    public boolean w;
    public SelectMode x;
    public final float x1;
    public float y;
    public CornerState y1;
    public float z;

    public final Paint getBitmapPaint() {
        return this.j;
    }

    public final float getConfigAlpha() {
        return this.f;
    }

    public final Bitmap getConfigBmp() {
        return this.a;
    }

    public final int getConfigDiffusion() {
        return this.d;
    }

    public final int getConfigDiffusionDirection() {
        return this.e;
    }

    public final long getConfigGap() {
        return this.g;
    }

    public final long getConfigLongevity() {
        return this.b;
    }

    public final int getConfigRotation() {
        return this.c;
    }

    public final float getConfigScale() {
        return this.h;
    }

    public final float[] getDrawZoomPoints() {
        return this.H1;
    }

    public final CornerState getLastZoomPosition() {
        return this.y1;
    }

    public final InterfaceC1376210lo8 getListener() {
        return this.T1;
    }

    public final PointF getReuseDawCirclePointF() {
        return this.L0;
    }

    public final float[] getReuseDrawRectPoints() {
        return this.H0;
    }

    public final int getZoomTopMargin() {
        return this.C1;
    }

    public final AIEraseZoomView getZoomView() {
        return this.p1;
    }

    public final String getAutoMaskPath() {
        return this.l.LIZ;
    }

    public final class Preview {
        public Bitmap LIZ;
        public Pair<? extends Matrix, ? extends Matrix> LIZJ;
        public final Lazy LJIIIIZZ;
        public final Matrix LIZIZ = new Matrix();
        public final float[] LIZLLL = new float[4];
        public final float[] LJ = new float[4];
        public final Matrix LJFF = new Matrix();
        public float[] LJI = new float[4];
        public float[] LJII = new float[4];

        public final ValueAnimator LIZIZ() {
            Object value = this.LJIIIIZZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (ValueAnimator) value;
        }

        public final Pair<Matrix, Matrix> LIZJ() {
            if (this.LIZJ == null) {
                AIEraseTouchView aIEraseTouchView = AIEraseTouchView.this;
                Bitmap bitmap = this.LIZ;
                Intrinsics.checkNotNull(bitmap);
                int width = bitmap.getWidth();
                Bitmap bitmap2 = this.LIZ;
                Intrinsics.checkNotNull(bitmap2);
                Matrix matrixLJIIIZ = aIEraseTouchView.LJIIIZ(new Size(width, bitmap2.getHeight()));
                Matrix matrix = new Matrix();
                matrixLJIIIZ.invert(matrix);
                float[] fArr = this.LIZLLL;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                Intrinsics.checkNotNull(this.LIZ);
                fArr[2] = r0.getWidth();
                float[] fArr2 = this.LIZLLL;
                Intrinsics.checkNotNull(this.LIZ);
                fArr2[3] = r0.getHeight();
                matrixLJIIIZ.mapPoints(this.LIZLLL);
                this.LIZJ = TuplesKt.to(matrixLJIIIZ, matrix);
            }
            Pair pair = this.LIZJ;
            Intrinsics.checkNotNull(pair);
            return pair;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x00eb  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x010d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ() {
            /*
                Method dump skipped, instructions count: 296
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView.Preview.LIZ():void");
        }

        public Preview() {
            this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(this, AIEraseTouchView.this, 91));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class SelectMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SelectMode[] $VALUES;
        public static final SelectMode AUTO;
        public static final SelectMode MANUAL;
        public static final SelectMode MOSAIC;

        public static EnumEntries<SelectMode> getEntries() {
            return $ENTRIES;
        }

        public static SelectMode[] values() {
            return (SelectMode[]) $VALUES.clone();
        }

        static {
            SelectMode selectMode = new SelectMode("AUTO", 0);
            AUTO = selectMode;
            SelectMode selectMode2 = new SelectMode("MANUAL", 1);
            MANUAL = selectMode2;
            SelectMode selectMode3 = new SelectMode("MOSAIC", 2);
            MOSAIC = selectMode3;
            SelectMode[] selectModeArr = {selectMode, selectMode2, selectMode3};
            $VALUES = selectModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(selectModeArr);
        }

        public static SelectMode valueOf(String str) {
            return (SelectMode) Enum.valueOf(SelectMode.class, str);
        }

        public SelectMode(String str, int i) {
        }
    }

    private final Handler getDrawCircleGuideHandler() {
        return (Handler) this.V.getValue();
    }

    private final Runnable getDrawCircleGuideRunnable() {
        return (Runnable) this.W.getValue();
    }

    private final Paint getMaskRegionPaint() {
        return (Paint) this.L1.getValue();
    }

    private final ValueAnimator getRefreshAnimator() {
        return (ValueAnimator) this.P0.getValue();
    }

    private final Paint getTouchBorderPaint() {
        return (Paint) this.T.getValue();
    }

    private final Path getTouchBorderPath() {
        return (Path) this.f13329J.getValue();
    }

    private final Matrix getTouchBorderPathMatrix() {
        return (Matrix) this.M.getValue();
    }

    private final PathMeasure getTouchBorderPathMeasure() {
        return (PathMeasure) this.L.getValue();
    }

    private final float[] getTouchBorderPosFloat() {
        return (float[]) this.N.getValue();
    }

    private final float[] getTouchBorderTanFloat() {
        return (float[]) this.f13330O.getValue();
    }

    private final Paint getTouchCirclePaint() {
        return (Paint) this.E.getValue();
    }

    private final int getTouchSlotSquare() {
        return ((Number) this.C.getValue()).intValue();
    }

    private final VelocityTracker getVelocityTracker() {
        if (this.P1 == null) {
            this.P1 = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.P1;
        Intrinsics.checkNotNull(velocityTracker);
        return velocityTracker;
    }

    private final float getZoomViewHeight() {
        return ((Number) this.v1.getValue()).floatValue();
    }

    private final float getZoomViewWidth() {
        return ((Number) this.u1.getValue()).floatValue();
    }

    public final int getTouchBorderEndColor() {
        return ((Number) this.R.getValue()).intValue();
    }

    public final Region getTouchBorderRegion() {
        return (Region) this.K.getValue();
    }

    public final RadialGradient getTouchBorderShader() {
        return (RadialGradient) this.S.getValue();
    }

    public final int getTouchBorderStartColor() {
        return ((Number) this.Q.getValue()).intValue();
    }

    public final int getTouchPathColor() {
        return ((Number) this.F.getValue()).intValue();
    }

    public final Paint getTouchPathPaint() {
        return (Paint) this.G.getValue();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        AIEraseZoomView aIEraseZoomView = this.p1;
        if (aIEraseZoomView != null) {
            aIEraseZoomView.invalidate();
        }
    }

    public final Pair<Matrix, Matrix> getAutoSupportRegionMatrix() {
        if (this.o == null) {
            Matrix matrixLJIIIZ = LJIIIZ(this.p);
            Matrix matrix = new Matrix();
            matrixLJIIIZ.invert(matrix);
            this.o = TuplesKt.to(matrixLJIIIZ, matrix);
        }
        Pair pair = this.o;
        Intrinsics.checkNotNull(pair);
        return pair;
    }

    public final String getManualMaskPath() {
        String strLJIIIIZZ;
        InterfaceC1376210lo8 interfaceC1376210lo8 = this.T1;
        if (interfaceC1376210lo8 == null || (strLJIIIIZZ = interfaceC1376210lo8.LJIIIIZZ(String.valueOf(System.currentTimeMillis()))) == null) {
            return "";
        }
        return strLJIIIIZZ;
    }

    public final void LIZ() {
        Selected selected = this.l;
        ((ArrayList) selected.LIZIZ).clear();
        selected.LIZJ.reset();
        ((ArrayList) selected.LIZLLL).clear();
        ((ArrayList) selected.LJ).clear();
        selected.LIZ = "";
        selected.LJFF.LIZIZ.clear();
        AIEraseTouchView.this.invalidate();
    }

    public final void setConfigAlpha(float f) {
        this.f = f;
    }

    public final void setConfigBmp(Bitmap bitmap) {
        this.a = bitmap;
    }

    public final void setConfigDiffusion(int i) {
        this.d = i;
    }

    public final void setConfigDiffusionDirection(int i) {
        this.e = i;
    }

    public final void setConfigGap(long j) {
        this.g = j;
    }

    public final void setConfigRotation(int i) {
        this.c = i;
    }

    public final void setConfigScale(float f) {
        this.h = f;
    }

    public final void setListener(InterfaceC1376210lo8 interfaceC1376210lo8) {
        this.T1 = interfaceC1376210lo8;
    }

    public final void setZoomTopMargin(int i) {
        this.C1 = i;
    }

    public final void setZoomView(AIEraseZoomView aIEraseZoomView) {
        this.p1 = aIEraseZoomView;
    }

    public final void setDrawZoomPoints(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        this.H1 = fArr;
    }

    public final void setIsDrawFakePreview(boolean z) {
        this.B = z;
        invalidate();
    }

    public final void setIsKeepTouchPath(boolean z) {
        this.v = z;
        invalidate();
    }

    public final void setLastZoomPosition(CornerState cornerState) {
        Intrinsics.checkNotNullParameter(cornerState, "<set-?>");
        this.y1 = cornerState;
    }

    public final void setConfigLongevity(long j) {
        this.b = j;
        getRefreshAnimator().setDuration(this.b);
    }

    public final void setFakeBitmap(Bitmap resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        C1376280loF c1376280loF = this.b1;
        c1376280loF.LIZ = resource;
        c1376280loF.LIZIZ = null;
        invalidate();
    }

    public final void setIsDrawSelectBorder(boolean z) {
        this.w = z;
        if (z) {
            Selected selected = this.l;
            selected.LJIL = 0;
            selected.LJJ = 0.0f;
        }
        invalidate();
    }

    public final void setMosaicBmp(Bitmap bitmap) {
        C1376260loD c1376260loD = this.g1;
        c1376260loD.LIZ = bitmap;
        c1376260loD.LIZIZ = null;
        invalidate();
    }

    public final void setSelectTab(SelectMode newTab) {
        Intrinsics.checkNotNullParameter(newTab, "newTab");
        this.x = newTab;
        invalidate();
    }

    private final void setAutoSupportRegionSize(Size size) {
        this.p = size;
        this.o = null;
        this.n = new Region(0, 0, size.getWidth(), size.getHeight());
    }

    public final void setCircleRadius(float f) {
        this.D = f;
        getTouchPathPaint().setStrokeWidth(2 * this.D);
        invalidate();
    }

    public static float LIZJ(MotionEvent motionEvent) {
        float fAbs = Math.abs(motionEvent.getX(0) - motionEvent.getX(1));
        float fAbs2 = Math.abs(motionEvent.getY(0) - motionEvent.getY(1));
        double dSqrt = Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2));
        if (dSqrt < 200.0d) {
            return 200.0f;
        }
        return (float) dSqrt;
    }

    public final class Selected {
        public final Lazy LJIIIIZZ;
        public final Lazy LJIIIZ;
        public final Lazy LJIIJ;
        public final Lazy LJIIJJI;
        public int LJIL;
        public float LJJ;
        public final Region LJJI;
        public final PathMeasure LJJIFFI;
        public final List<Path> LJJII;
        public String LIZ = "";
        public final List<C1376270loE> LIZIZ = new ArrayList();
        public final Path LIZJ = new Path();
        public final List<Path> LIZLLL = new ArrayList();
        public final List<Path> LJ = new ArrayList();
        public C1375970lnk LJFF = new C1375970lnk((String) null, 3);
        public final C1376170lo4 LJI = new C1376170lo4(0);
        public final Path LJII = new Path();
        public final float LJIIL = C556170Lkq.LIZIZ(20);
        public final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 936));
        public final float LJIILJJIL = C556170Lkq.LIZ(1.5f);
        public final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 935));
        public final Path LJIILLIIL = new Path();
        public final Matrix LJIIZILJ = new Matrix();
        public final float[] LJIJ = new float[9];
        public final Matrix LJIJI = new Matrix();
        public final float[] LJIJJ = new float[2];
        public final float[] LJIJJLI = new float[2];

        public final Pair<List<Path>, List<Path>> LIZ(Path path) {
            if (path.isEmpty()) {
                return new Pair<>(new ArrayList(), new ArrayList());
            }
            PathMeasure pathMeasure = this.LJJIFFI;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            AIEraseTouchView aIEraseTouchView = AIEraseTouchView.this;
            pathMeasure.setPath(path, true);
            do {
                Path path2 = new Path();
                pathMeasure.getSegment(0.0f, pathMeasure.getLength(), path2, true);
                if (pathMeasure.getLength() > aIEraseTouchView.D) {
                    arrayList.add(path2);
                }
                if (pathMeasure.getLength() > 6 * aIEraseTouchView.D) {
                    arrayList2.add(path2);
                }
            } while (pathMeasure.nextContour());
            return new Pair<>(arrayList, arrayList2);
        }

        public Selected() {
            this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(AIEraseTouchView.this, 705));
            this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(AIEraseTouchView.this, 704));
            this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(AIEraseTouchView.this, 703));
            this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(AIEraseTouchView.this, this, 92));
            new Path();
            this.LJJI = new Region();
            this.LJJIFFI = new PathMeasure();
            this.LJJII = new ArrayList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void LIZIZ(final Path touchPath, boolean z) {
            ArrayList arrayList;
            Pair<Boolean, Boolean> pair;
            String strLJIIIIZZ;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            Intrinsics.checkNotNullParameter(touchPath, "touchPath");
            Path path = new Path();
            AIEraseTouchView.this.getTouchPathPaint().getFillPath(touchPath, path);
            Path path2 = new Path();
            AIEraseTouchView aIEraseTouchView = AIEraseTouchView.this;
            aIEraseTouchView.getTouchBorderRegion().setEmpty();
            int i = 0;
            aIEraseTouchView.getTouchBorderRegion().setPath(path, new Region(0, 0, aIEraseTouchView.getWidth(), aIEraseTouchView.getHeight()));
            aIEraseTouchView.getTouchBorderRegion().getBoundaryPath(path2);
            Matrix matrix = new Matrix();
            AIEraseTouchView.this.V0.LIZIZ.invert(matrix);
            path.transform(matrix);
            path2.transform(matrix);
            AIEraseTouchView aIEraseTouchView2 = AIEraseTouchView.this;
            if (aIEraseTouchView2.x == SelectMode.MOSAIC) {
                aIEraseTouchView2.v = false;
                ArrayList arrayList2 = new ArrayList(this.LJFF.LIZIZ);
                arrayList2.add(new C1376170lo4(new Matrix(), path));
                C1375970lnk c1375970lnk = this.LJFF;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                c1375970lnk.getClass();
                this.LJFF = new C1375970lnk(string, arrayList2);
                final AIEraseTouchView aIEraseTouchView3 = AIEraseTouchView.this;
                TimonTransmit.android_view_View_post(aIEraseTouchView3, new Runnable() { // from class: X.0lo6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strLJIIIIZZ2;
                        AIEraseTouchView.Selected selected = this.a;
                        InterfaceC1376210lo8 listener = aIEraseTouchView3.getListener();
                        if (listener == null || (strLJIIIIZZ2 = listener.LJIIIIZZ(String.valueOf(System.currentTimeMillis()))) == null) {
                            strLJIIIIZZ2 = "";
                        }
                        selected.getClass();
                        selected.LIZ = strLJIIIIZZ2;
                        InterfaceC1376210lo8 listener2 = aIEraseTouchView3.getListener();
                        if (listener2 != null) {
                            listener2.LJII(touchPath, new C1375960lnj(new ArrayList(this.a.LIZIZ), new Path(this.a.LIZJ), C1375970lnk.LIZ(this.a.LJFF), this.a.LIZ));
                        }
                    }
                });
            } else {
                this.LJI.LIZ.set(path);
                this.LJI.LIZIZ.reset();
                this.LJII.set(path2);
                final AIEraseTouchView aIEraseTouchView4 = AIEraseTouchView.this;
                SelectMode selectMode = aIEraseTouchView4.x;
                if (selectMode == SelectMode.MANUAL) {
                    aIEraseTouchView4.v = true;
                    TimonTransmit.android_view_View_post(aIEraseTouchView4, new Runnable() { // from class: X.0lo7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String strLJIIIIZZ2;
                            AIEraseTouchView.Selected selected = this.a;
                            InterfaceC1376210lo8 listener = aIEraseTouchView4.getListener();
                            if (listener == null || (strLJIIIIZZ2 = listener.LJIIIIZZ(String.valueOf(System.currentTimeMillis()))) == null) {
                                strLJIIIIZZ2 = "";
                            }
                            selected.getClass();
                            selected.LIZ = strLJIIIIZZ2;
                            InterfaceC1376210lo8 listener2 = aIEraseTouchView4.getListener();
                            if (listener2 != null) {
                                listener2.LJ(touchPath, new C1375960lnj(new ArrayList(this.a.LIZIZ), new Path(this.a.LIZJ), C1375970lnk.LIZ(this.a.LJFF), this.a.LIZ));
                            }
                        }
                    });
                } else if (selectMode == SelectMode.AUTO) {
                    path.transform(aIEraseTouchView4.getAutoSupportRegionMatrix().getSecond());
                    final ArrayList arrayList3 = new ArrayList(this.LIZIZ);
                    final Path path3 = new Path(this.LIZJ);
                    final String str = this.LIZ;
                    List<C1376270loE> list = AIEraseTouchView.this.f13331m;
                    if (list != null) {
                        arrayList = new ArrayList(list);
                    } else {
                        arrayList = new ArrayList();
                    }
                    System.currentTimeMillis();
                    ArrayList arrayList4 = new ArrayList();
                    AIEraseTouchView aIEraseTouchView5 = AIEraseTouchView.this;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C1376270loE c1376270loE = (C1376270loE) it.next();
                        c1376270loE.LJ = null;
                        c1376270loE.LJFF = i;
                        Path path4 = new Path(path);
                        path4.op(c1376270loE.LIZLLL, Path.Op.INTERSECT);
                        if (!path4.isEmpty()) {
                            this.LJJI.setEmpty();
                            this.LJJI.setPath(path4, aIEraseTouchView5.n);
                            Rect rect = new Rect();
                            RegionIterator regionIterator = new RegionIterator(this.LJJI);
                            int iWidth = 0;
                            while (regionIterator.next(rect)) {
                                iWidth += rect.width() * rect.height();
                            }
                            if (iWidth > 0) {
                                c1376270loE.LJ = path4;
                                c1376270loE.LJFF = iWidth;
                                arrayList4.add(c1376270loE);
                            }
                            i = 0;
                        }
                    }
                    if (arrayList4.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList4, new AComparatorS78S0000000_25(74));
                    }
                    if (!arrayList4.isEmpty()) {
                        System.currentTimeMillis();
                        float width = AIEraseTouchView.this.D / (r0.getWidth() / AIEraseTouchView.this.p.getWidth());
                        double d = width * width * 3.141592653589793d;
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it2 = arrayList4.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i2 = ((C1376270loE) next).LJFF;
                            float f = i2 / r0.LIZJ;
                            double d2 = i2;
                            if (d2 > 3.0f * d) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (d2 > 1.5f * d && f > 0.05f) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (d2 > 0.75f * d && f > 0.1f) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (f > 0.2f) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z2 || z3 || z4 || z5) {
                                arrayList5.add(next);
                            }
                        }
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList5);
                        if (mutableList.isEmpty()) {
                            mutableList.add(CollectionsKt___CollectionsKt.first((List) arrayList4));
                        }
                        arrayList4 = mutableList;
                    }
                    InterfaceC1376210lo8 listener = AIEraseTouchView.this.getListener();
                    if (listener == null || (pair = listener.LIZIZ(new ArrayList(arrayList4), arrayList, touchPath)) == null) {
                        pair = new Pair<>(Boolean.TRUE, Boolean.FALSE);
                    }
                    boolean zBooleanValue = pair.getFirst().booleanValue();
                    AIEraseTouchView.this.v = pair.getSecond().booleanValue();
                    if (!zBooleanValue) {
                        return;
                    }
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj : arrayList4) {
                        if (((ArrayList) this.LIZIZ).contains(obj)) {
                            arrayList6.add(obj);
                        }
                    }
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj2 : arrayList4) {
                        if (!((ArrayList) this.LIZIZ).contains(obj2)) {
                            arrayList7.add(obj2);
                        }
                    }
                    boolean z6 = true;
                    if (z && (!arrayList6.isEmpty())) {
                        ((ArrayList) this.LIZIZ).removeAll(arrayList6);
                        Path path5 = this.LIZJ;
                        System.currentTimeMillis();
                        Iterator it3 = arrayList6.iterator();
                        while (it3.hasNext()) {
                            path5.op(((C1376270loE) it3.next()).LIZLLL, Path.Op.DIFFERENCE);
                        }
                    } else {
                        z6 = false;
                    }
                    ArrayList arrayList8 = new ArrayList();
                    Iterator it4 = arrayList7.iterator();
                    while (it4.hasNext()) {
                        Object next2 = it4.next();
                        if (((C1376270loE) next2).LIZ != 0) {
                            arrayList8.add(next2);
                        }
                    }
                    boolean z7 = !arrayList8.isEmpty();
                    if (z7) {
                        ((ArrayList) this.LIZIZ).addAll(arrayList8);
                        Path path6 = this.LIZJ;
                        System.currentTimeMillis();
                        Iterator it5 = arrayList8.iterator();
                        while (it5.hasNext()) {
                            path6.op(((C1376270loE) it5.next()).LIZLLL, Path.Op.UNION);
                        }
                    }
                    if (!z6 && !z7) {
                        return;
                    }
                    Pair<List<Path>, List<Path>> pairLIZ = LIZ(this.LIZJ);
                    ((ArrayList) this.LIZLLL).clear();
                    ((ArrayList) this.LIZLLL).addAll(pairLIZ.getFirst());
                    ((ArrayList) this.LJ).clear();
                    ((ArrayList) this.LJ).addAll(pairLIZ.getSecond());
                    InterfaceC1376210lo8 listener2 = AIEraseTouchView.this.getListener();
                    if (listener2 == null || (strLJIIIIZZ = listener2.LJIIIIZZ(String.valueOf(System.currentTimeMillis()))) == null) {
                        strLJIIIIZZ = "";
                    }
                    this.LIZ = strLJIIIIZZ;
                    final AIEraseTouchView aIEraseTouchView6 = AIEraseTouchView.this;
                    TimonTransmit.android_view_View_post(aIEraseTouchView6, new Runnable() { // from class: X.0lo5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1375960lnj c1375960lnj = new C1375960lnj(arrayList3, path3, C1375970lnk.LIZ(this.LJFF), str);
                            C1375960lnj c1375960lnj2 = new C1375960lnj(new ArrayList(this.LIZIZ), new Path(this.LIZJ), C1375970lnk.LIZ(this.LJFF), this.LIZ);
                            InterfaceC1376210lo8 listener3 = aIEraseTouchView6.getListener();
                            if (listener3 != null) {
                                listener3.LIZ(c1375960lnj, c1375960lnj2, touchPath);
                            }
                        }
                    });
                }
            }
            System.currentTimeMillis();
        }
    }

    public final Bitmap LIZIZ(Size size) {
        if (size == null) {
            return null;
        }
        try {
            Matrix matrix = new Matrix();
            float width = size.getWidth() / this.p.getWidth();
            matrix.postScale(width, width);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
            canvas.setMatrix(matrix);
            Iterator<C1376270loE> it = this.l.LIZIZ.iterator();
            while (it.hasNext()) {
                canvas.drawPath(it.next().LIZLLL, getMaskRegionPaint());
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.era.ui.aie2", "gautmasbit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final Bitmap LIZLLL(Size size) {
        if (size == null) {
            return null;
        }
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
            Matrix matrix = new Matrix();
            LJIIIZ(size).invert(matrix);
            canvas.setMatrix(matrix);
            Path path = new Path(this.H);
            getTouchPathPaint().getFillPath(this.H, path);
            Matrix matrix2 = new Matrix();
            this.V0.LIZIZ.invert(matrix2);
            path.transform(matrix2);
            canvas.drawPath(path, getMaskRegionPaint());
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.era.ui.aie2", "gman1masbit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final Matrix LJIIIZ(Size size) {
        Matrix matrix = new Matrix();
        if (size.getWidth() / size.getHeight() > getWidth() / getHeight()) {
            float width = getWidth() / size.getWidth();
            matrix.postTranslate(0.0f, ((getHeight() / width) - size.getHeight()) / 2.0f);
            matrix.postScale(width, width);
            return matrix;
        }
        float height = getHeight() / size.getHeight();
        matrix.postTranslate(((getWidth() / height) - size.getWidth()) / 2.0f, 0.0f);
        matrix.postScale(height, height);
        return matrix;
    }

    public final void setSelectRegion(C1375960lnj selectRegion) {
        Intrinsics.checkNotNullParameter(selectRegion, "selectRegion");
        Selected selected = this.l;
        selected.getClass();
        selected.LJFF = C1375970lnk.LIZ(selectRegion.LIZJ);
        ((ArrayList) selected.LIZIZ).clear();
        ((ArrayList) selected.LIZIZ).addAll(selectRegion.LIZ);
        selected.LIZJ.reset();
        selected.LIZJ.set(selectRegion.LIZIZ);
        Pair<List<Path>, List<Path>> pairLIZ = selected.LIZ(selected.LIZJ);
        ((ArrayList) selected.LIZLLL).clear();
        ((ArrayList) selected.LIZLLL).addAll(pairLIZ.getFirst());
        ((ArrayList) selected.LJ).clear();
        ((ArrayList) selected.LJ).addAll(pairLIZ.getSecond());
        AIEraseTouchView.this.l.LIZ = selectRegion.LIZLLL;
        System.currentTimeMillis();
        AIEraseTouchView.this.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x023b A[PHI: r1
      0x023b: PHI (r1v12 float) = (r1v11 float), (r1v16 float) binds: [B:50:0x0233, B:52:0x0239] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r14) {
        /*
            Method dump skipped, instructions count: 864
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView.onDraw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x023a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 955
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LJI(List<C1376270loE> list, Size box) {
        Intrinsics.checkNotNullParameter(box, "box");
        this.f13331m = list;
        setAutoSupportRegionSize(box);
    }

    public final void LJII(long j, boolean z) {
        QmiHandler.removeCallbacksAndMessages2(getDrawCircleGuideHandler(), null);
        if (z) {
            this.U = true;
            getDrawCircleGuideHandler().postDelayed(getDrawCircleGuideRunnable(), j);
        } else {
            this.U = false;
        }
        invalidate();
    }

    public final void LJIIIIZZ(Bitmap resource, String uuid) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Preview preview = this.V0;
        preview.LIZ = resource;
        preview.LIZJ = null;
        Selected selected = this.l;
        List<C1376170lo4> selected2 = selected.LJFF.LIZIZ;
        Intrinsics.checkNotNullParameter(selected2, "selected");
        selected.LJFF = new C1375970lnk(uuid, selected2);
        invalidate();
    }

    public final CornerState LJ(int i, int i2) {
        float f = i;
        float zoomViewWidth = (f - getZoomViewWidth()) - this.x1;
        float zoomViewWidth2 = f + getZoomViewWidth() + this.x1;
        float zoomViewHeight = ((i2 - getZoomViewHeight()) - this.C1) - this.x1;
        CornerState cornerState = this.y1;
        CornerState cornerState2 = CornerState.NEAR_LEFT_CORNER;
        if (cornerState == cornerState2 && zoomViewWidth < 0.0f && zoomViewHeight < 0.0f) {
            this.y1 = CornerState.NEAR_RIGHT_CORNER;
        } else if (cornerState == CornerState.NEAR_RIGHT_CORNER && zoomViewWidth2 > getWidth() && zoomViewHeight < 0.0f) {
            this.y1 = cornerState2;
        }
        return this.y1;
    }

    public AIEraseTouchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 600L;
        this.c = 360;
        this.d = CameraPositionSearchWaitTime.DEFAULT;
        this.e = 45;
        this.f = 1.0f;
        this.g = 90L;
        this.h = 1.0f;
        this.i = true;
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        this.j = paint;
        this.k = new ArrayList();
        this.l = new Selected();
        this.n = new Region();
        this.p = new Size(0, 0);
        this.r = new SecureRandom();
        this.x = SelectMode.AUTO;
        this.y = Float.MAX_VALUE;
        this.z = Float.MAX_VALUE;
        this.A = -1.0f;
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 942));
        this.D = C556170Lkq.LIZIZ(13);
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(408));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 708));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 941));
        this.H = new Path();
        this.I = new Path();
        this.f13329J = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(659));
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(669));
        this.L = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(661));
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(660));
        this.N = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(662));
        this.f13330O = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(663));
        this.P = C556170Lkq.LIZIZ(30);
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 707));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 706));
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 940));
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 939));
        this.V = LazyKt__LazyJVMKt.lazy((AIEraseTouchView$drawCircleGuideHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView$drawCircleGuideHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AIEraseTouchView$drawCircleGuideHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.W = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 937));
        this.H0 = new float[4];
        this.L0 = new PointF();
        this.P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 938));
        this.V0 = new Preview();
        this.b1 = new C1376280loF(this);
        this.g1 = new C1376260loD(this);
        this.u1 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1014));
        this.v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1013));
        this.x1 = C556170Lkq.LIZIZ(20);
        this.y1 = CornerState.NEAR_LEFT_CORNER;
        this.H1 = new float[4];
        this.L1 = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(968));
        new DecelerateInterpolator();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r15, int r16, android.graphics.Canvas r17) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView.LJFF(int, int, android.graphics.Canvas):void");
    }

    public final void LJIIJ(final Boolean bool, final float f, final float f2, boolean z) {
        if (z) {
            this.y1 = CornerState.NEAR_LEFT_CORNER;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0lo9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1376210lo8 listener = this.a.getListener();
                if (listener != null) {
                    listener.LJI(bool, this.a.LJ((int) f, (int) f2));
                }
            }
        });
    }
}
