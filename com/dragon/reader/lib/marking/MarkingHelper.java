package com.dragon.reader.lib.marking;

import X.C2216361Bi3;
import X.HandlerC2216281Bhv;
import X.InterfaceC2215941BhN;
import X.InterfaceC2216411Bi8;
import X.RunnableC2216311Bhy;
import Y.AUListenerS40S0110000_47;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.dispatcher.IReceiver;
import com.dragon.reader.lib.drawlevel.span.ReaderMarkingSpan;
import com.dragon.reader.lib.marking.MarkingHelper;
import com.dragon.reader.lib.marking.MarkingInfo;
import com.dragon.reader.lib.marking.MarkingPointer;
import com.dragon.reader.lib.marking.model.MarkingInterval;
import com.dragon.reader.lib.marking.model.SelectionConfig;
import com.dragon.reader.lib.marking.model.TargetTextBlock;
import com.dragon.reader.lib.model.PageSelectedArgs;
import com.dragon.reader.lib.model.range.DragonIntRange;
import com.dragon.reader.lib.pager.AbsFrameController;
import com.dragon.reader.lib.pager.FramePager;
import com.dragon.reader.lib.parserlevel.ReaderCacheManager;
import com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.framechange.PageChange;
import com.dragon.reader.lib.util.LineUtils;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import com.dragon.reader.lib.util.exfunction.PageExKt;
import com.dragon.reader.lib.utils.ListProxy;
import com.dragon.reader.lib.utils.ListUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes43.dex */
public final class MarkingHelper implements InterfaceC2216411Bi8 {
    public static final int LJJII = ViewConfiguration.getLongPressTimeout();
    public final int LIZ;
    public final int LIZIZ;
    public final FramePager LIZLLL;
    public final int LJ;
    public MarkingPointer LJIIL;
    public MarkingPointer LJIILIIL;
    public MarkingPointer LJIILJJIL;
    public boolean LJIILL;
    public OnSelectionListener LJIIZILJ;
    public SelectionConfig LJIJ;
    public boolean LJIJJ;
    public RunnableC2216311Bhy LJIJJLI;
    public final HandlerC2216281Bhv LJJ;
    public boolean LJJI;
    public ValueAnimator LJJIFFI;
    public int LIZJ = LJJII;
    public final PointF LJFF = new PointF();
    public final PointF LJI = new PointF();
    public final RectF LJII = new RectF();
    public final Rect LJIIIIZZ = new Rect();
    public final PointF LJIIIZ = new PointF();
    public final PointF LJIIJ = new PointF();
    public int LJIIJJI = 0;
    public final MarkingInfo LJIILLIIL = new MarkingInfo();
    public boolean LJIJI = true;
    public final C2216361Bi3 LJIL = new Object() { // from class: X.1Bi3
    };

    public interface OnSelectionListener {
        boolean canScroll(MarkingInfo markingInfo, IDragonPage iDragonPage, IDragonPage iDragonPage2);

        boolean isEnableMarking(IDragonPage iDragonPage);

        void onSelectionCancel();

        void onSelectionChanged(MarkingInfo markingInfo, int i);

        void onStartDragging(MarkingPointer markingPointer);

        SelectionConfig onStartMarking(AbsMarkingLine absMarkingLine, TargetTextBlock targetTextBlock);
    }

    public final boolean LJIIL() {
        if (this.LJIIJJI == 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIILIIL() {
        if (this.LIZLLL.getPageTurnMode() != 4 && this.LIZLLL.getPageTurnMode() != 5) {
            return false;
        }
        return true;
    }

    public final void LJIJ() {
        this.LJJI = false;
        if (this.LJJIFFI != null) {
            ReaderLog.info("MarkingHelper", "停止动画", new Object[0]);
            this.LJJIFFI.removeAllUpdateListeners();
            this.LJJIFFI.end();
            this.LJJIFFI = null;
        }
    }

    public final void LJIIJJI() {
        AbsFrameController controller = this.LIZLLL.getController();
        if (controller != null) {
            if (LJIILIIL()) {
                this.LIZLLL.invalidate();
            }
            ReaderUtils.LIZJ(controller.getPreviousView());
            ReaderUtils.LIZJ(controller.getCurrentView());
            ReaderUtils.LIZJ(controller.getNextView());
        }
    }

    public final void LJIIZILJ() {
        ReaderLog.info("MarkingHelper", "重置划线状态", new Object[0]);
        int i = this.LJIIJJI;
        LJIJ();
        this.LJIIJJI = 0;
        this.LJIILJJIL = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        QmiHandler.removeCallbacksAndMessages2(this.LJJ, null);
        Iterator it = ((ArrayList) this.LJIILLIIL.LIZJ).iterator();
        while (it.hasNext()) {
            AbsMarkingLine absMarkingLine = (AbsMarkingLine) it.next();
            absMarkingLine.removeCustomAttrsRange(ReaderMarkingSpan.class, 0, absMarkingLine.getText().length());
        }
        MarkingInfo markingInfo = this.LJIILLIIL;
        markingInfo.LIZLLL = null;
        markingInfo.LJ = null;
        markingInfo.LJI = null;
        ((ArrayList) markingInfo.LIZJ).clear();
        markingInfo.LJFF.clear();
        markingInfo.LIZ = "";
        markingInfo.LIZIZ = "";
        OnSelectionListener onSelectionListener = this.LJIIZILJ;
        if (onSelectionListener != null && i != 0) {
            onSelectionListener.onSelectionCancel();
        }
        getClass();
        LJIIJJI();
    }

    public final void LJI(MarkingPointer markingPointer) {
        boolean z;
        AbsMarkingLine absMarkingLine = markingPointer.LJI;
        int i = markingPointer.LJ;
        if (markingPointer == this.LJIIL) {
            z = true;
        } else {
            z = false;
        }
        markingPointer.LJFF = absMarkingLine.getEndpointByOffsetInPara(i, z);
    }

    public final void LJIILL(int i) {
        ReaderLog.info("MarkingHelper", "当前选中信息为: %s, selectionMode = %d.", this.LJIILLIIL, Integer.valueOf(i));
        OnSelectionListener onSelectionListener = this.LJIIZILJ;
        if (onSelectionListener != null) {
            onSelectionListener.onSelectionChanged(this.LJIILLIIL, i);
        }
    }

    public static String LJFF(StringBuilder sb) {
        if (sb.length() <= 0) {
            return sb.toString();
        }
        if (sb.charAt(sb.length() - 1) == '\n') {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public final boolean LJ(MotionEvent motionEvent) {
        float fAbs = Math.abs(motionEvent.getX() - this.LJFF.x);
        float fAbs2 = Math.abs(motionEvent.getY() - this.LJFF.y);
        int i = this.LJ;
        if (fAbs <= i && fAbs2 <= i) {
            return false;
        }
        return true;
    }

    public final List<AbsMarkingLine> LJIIIIZZ(String str) {
        AbsFrameController controller = this.LIZLLL.getController();
        if (controller == null) {
            return Collections.emptyList();
        }
        List<AbsMarkingLine> allLines = PageExKt.getAllLines(ReaderCacheManager.Companion.getInstance(controller.a).getPageList(str), AbsMarkingLine.class);
        if (ListUtils.isEmpty(allLines)) {
            ReaderLog.e("line list is null, chapterId is %s", str);
            return Collections.emptyList();
        }
        return allLines;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<AbsMarkingLine> LJIIIZ(final MarkingInfo markingInfo) {
        List screenList;
        final Class<ReaderMarkingSpan> cls = ReaderMarkingSpan.class;
        ArrayList arrayList = new ArrayList();
        List list = arrayList;
        if (markingInfo != null) {
            List<AbsMarkingLine> list2 = markingInfo.LIZJ;
            list = arrayList;
            if (list2 != null) {
                list = arrayList;
                if (!((ArrayList) list2).isEmpty()) {
                    AbsFrameController controller = this.LIZLLL.getController();
                    list = arrayList;
                    if (controller != null) {
                        list = arrayList;
                        if (controller.isClientAvailable()) {
                            markingInfo.LJII = -1.0f;
                            markingInfo.LJIIIIZZ = -1.0f;
                            if (LJIILIIL()) {
                                screenList = controller.getScreenList(new Function3<IDragonLine, Float, Float, Boolean>() { // from class: X.1BgG
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Boolean invoke(IDragonLine iDragonLine, Float f, Float f2) {
                                        boolean z;
                                        IDragonLine iDragonLine2 = iDragonLine;
                                        MarkingHelper markingHelper = this.b;
                                        Class cls2 = cls;
                                        markingHelper.getClass();
                                        if ((iDragonLine2 instanceof AbsMarkingLine) && ((AbsMarkingLine) iDragonLine2).isMarkingLine(cls2)) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        return Boolean.valueOf(z);
                                    }
                                }, new Function3<View, IDragonPage, List<? extends IDragonLine>, Unit>() { // from class: X.1Bhw
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Unit invoke(View view, IDragonPage iDragonPage, List<? extends IDragonLine> list3) {
                                        View view2 = view;
                                        IDragonPage iDragonPage2 = iDragonPage;
                                        List<? extends IDragonLine> list4 = list3;
                                        if (!list4.isEmpty()) {
                                            IDragonLine iDragonLine = list4.get(0);
                                            if (iDragonPage2.getLineList().contains(iDragonLine)) {
                                                markingInfo.LJII = iDragonLine.getRenderRectF().top + view2.getTop();
                                            }
                                            IDragonLine iDragonLine2 = list4.get(list4.size() - 1);
                                            if (iDragonPage2.getLineList().contains(iDragonLine2)) {
                                                markingInfo.LJIIIIZZ = iDragonLine2.getRenderRectF().bottom + view2.getTop();
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            } else {
                                ListProxy<IDragonLine> lineList = controller.getCurrentPageData().getLineList();
                                for (int i = 0; i < lineList.size(); i++) {
                                    IDragonLine iDragonLine = lineList.get(i);
                                    if ((iDragonLine instanceof AbsMarkingLine) && ((AbsMarkingLine) iDragonLine).isMarkingLine(ReaderMarkingSpan.class)) {
                                        arrayList.add(iDragonLine);
                                    }
                                }
                                boolean zIsEmpty = arrayList.isEmpty();
                                screenList = arrayList;
                                if (!zIsEmpty) {
                                    markingInfo.LJII = ((AbsDragonLine) arrayList.get(0)).getRenderRectF().top;
                                    markingInfo.LJIIIIZZ = ((AbsDragonLine) arrayList.get(arrayList.size() - 1)).getRenderRectF().bottom;
                                    screenList = arrayList;
                                }
                            }
                            ReaderLog.info("MarkingHelper", "y range is (" + markingInfo.LJII + ", " + markingInfo.LJIIIIZZ + ")", new Object[0]);
                            list = screenList;
                        }
                    }
                }
            }
        }
        return list;
    }

    public final IDragonPage LJII(AbsFrameController absFrameController, PointF pointF) {
        if (LJIILIIL()) {
            if (LJIJI(absFrameController.getCurrentView(), pointF)) {
                return absFrameController.getCurrentPageData();
            }
            if (LJIJI(absFrameController.getNextView(), pointF)) {
                return absFrameController.getNextPageData();
            }
            if (LJIJI(absFrameController.getPreviousView(), pointF)) {
                return absFrameController.getPreviousPageData();
            }
            return null;
        }
        return absFrameController.getCurrentPageData();
    }

    public final boolean LJIJI(View view, PointF pointF) {
        view.getGlobalVisibleRect(this.LJIIIIZZ);
        if (this.LJIIIIZZ.contains((int) pointF.x, (int) pointF.y)) {
            pointF.y -= view.getTop();
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1Bi3] */
    public MarkingHelper(Context context, FramePager framePager) {
        TransmitHandler transmitHandler = new TransmitHandler() { // from class: X.1Bhv
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void LJI(Message message) {
                IDragonPage iDragonPageLJII;
                boolean z;
                int i;
                MarkingInterval markingInterval;
                IDragonPage previousPageData;
                int i2 = message.what;
                if (i2 != 1001) {
                    if (i2 == 1002) {
                        final MarkingHelper markingHelper = this.r;
                        final boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                        final AbsFrameController controller = markingHelper.LIZLLL.getController();
                        if (controller != null && controller.isClientAvailable()) {
                            IDragonPage currentPageData = controller.getCurrentPageData();
                            if (zBooleanValue) {
                                previousPageData = controller.getNextPageData();
                            } else {
                                previousPageData = controller.getPreviousPageData();
                            }
                            if (previousPageData != null) {
                                MarkingHelper.OnSelectionListener onSelectionListener = markingHelper.LJIIZILJ;
                                if (onSelectionListener != null && !onSelectionListener.canScroll(markingHelper.LJIILLIIL, currentPageData, previousPageData)) {
                                    return;
                                }
                                markingHelper.LJIILL = true;
                                controller.getClient().getRawDataObservable().register(new IReceiver<PageSelectedArgs>() { // from class: X.1Bhu
                                    /* JADX WARN: Removed duplicated region for block: B:31:0x0098 A[EDGE_INSN: B:32:0x0098->B:31:0x0098 BREAK  A[LOOP:0: B:12:0x0042->B:35:0x0042]] */
                                    @Override // com.dragon.reader.lib.dispatcher.IReceiver
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void onReceive(com.dragon.reader.lib.model.PageSelectedArgs r9) {
                                        /*
                                            r8 = this;
                                            com.dragon.reader.lib.model.PageSelectedArgs r9 = (com.dragon.reader.lib.model.PageSelectedArgs) r9
                                            com.dragon.reader.lib.marking.MarkingHelper r0 = r1
                                            r2 = 0
                                            r0.LJIILL = r2
                                            com.dragon.reader.lib.pager.AbsFrameController r0 = r2
                                            com.dragon.reader.lib.ReaderClient r0 = r0.getClient()
                                            com.dragon.reader.lib.dispatcher.raw.IRawDataObservable r0 = r0.getRawDataObservable()
                                            r0.unregister(r8)
                                            com.dragon.reader.lib.marking.MarkingHelper r0 = r1
                                            int r1 = r0.LJIIJJI
                                            r0 = 2
                                            if (r1 == r0) goto L25
                                            java.lang.Object[] r2 = new java.lang.Object[r2]
                                            java.lang.String r1 = "MarkingHelper"
                                            java.lang.String r0 = "不是拖动状态了，跨页后停止划线"
                                            com.dragon.reader.lib.util.ReaderLog.info(r1, r0, r2)
                                        L24:
                                            return
                                        L25:
                                            com.dragon.reader.lib.parserlevel.model.page.IDragonPage r1 = r9.getData()
                                            boolean r0 = r1 instanceof com.dragon.reader.lib.parserlevel.model.page.ContentPage
                                            if (r0 == 0) goto L24
                                            com.dragon.reader.lib.marking.MarkingHelper r5 = r1
                                            com.dragon.reader.lib.parserlevel.model.page.IDragonPage r6 = r9.getData()
                                            boolean r0 = r3
                                            r4 = 0
                                            if (r0 == 0) goto L6f
                                            if (r1 == 0) goto L98
                                            com.dragon.reader.lib.utils.ListProxy r7 = r1.getLineList()
                                            int r3 = r7.size()
                                        L42:
                                            int r3 = r3 + (-1)
                                            if (r3 < 0) goto L98
                                            java.lang.Object r2 = r7.get(r3)
                                            com.dragon.reader.lib.parserlevel.model.line.IDragonLine r2 = (com.dragon.reader.lib.parserlevel.model.line.IDragonLine) r2
                                            boolean r0 = r2 instanceof com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
                                            if (r0 == 0) goto L42
                                            com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine r2 = (com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine) r2
                                            com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph r0 = r2.getParentParagraph()
                                            com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph$Type r1 = r0.getType()
                                            com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph$Type r0 = com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph.Type.PARAGRAPH
                                            if (r1 != r0) goto L42
                                        L5e:
                                            r5.LJIIJ(r6, r2)
                                            com.dragon.reader.lib.marking.MarkingHelper r0 = r1
                                            X.1Bhy r0 = r0.LJIJJLI
                                            if (r0 == 0) goto L24
                                            r0.run()
                                            com.dragon.reader.lib.marking.MarkingHelper r0 = r1
                                            r0.LJIJJLI = r4
                                            return
                                        L6f:
                                            if (r1 == 0) goto L98
                                            com.dragon.reader.lib.utils.ListProxy r0 = r1.getLineList()
                                            java.util.Iterator r3 = r0.iterator()
                                        L79:
                                            boolean r0 = r3.hasNext()
                                            if (r0 == 0) goto L98
                                            java.lang.Object r2 = r3.next()
                                            com.dragon.reader.lib.parserlevel.model.line.IDragonLine r2 = (com.dragon.reader.lib.parserlevel.model.line.IDragonLine) r2
                                            boolean r0 = r2 instanceof com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
                                            if (r0 == 0) goto L79
                                            com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine r2 = (com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine) r2
                                            com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph r0 = r2.getParentParagraph()
                                            com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph$Type r1 = r0.getType()
                                            com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph$Type r0 = com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph.Type.PARAGRAPH
                                            if (r1 != r0) goto L79
                                            goto L5e
                                        L98:
                                            r2 = r4
                                            goto L5e
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C2216271Bhu.onReceive(java.lang.Object):void");
                                    }
                                });
                                if (zBooleanValue) {
                                    FramePager framePager2 = markingHelper.LIZLLL;
                                    framePager2.getClass();
                                    framePager2.LJIILJJIL(true, new C2216581BiP(new PageChange(), true, false, false, -1));
                                } else {
                                    FramePager framePager3 = markingHelper.LIZLLL;
                                    framePager3.getClass();
                                    framePager3.LJIILJJIL(false, new C2216581BiP(new PageChange(), true, false, false, -1));
                                }
                                markingHelper.LJIL.getClass();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                MarkingHelper markingHelper2 = this.r;
                PointF pointF = markingHelper2.LJI;
                int i3 = markingHelper2.LJIIJJI;
                if (i3 == 2) {
                    markingHelper2.LJIIJJI = 0;
                    return;
                }
                if (i3 == 3) {
                    markingHelper2.LJIIZILJ();
                }
                AbsFrameController controller2 = markingHelper2.LIZLLL.getController();
                if (controller2 == null || controller2.getClient() == null) {
                    return;
                }
                MarkingHelper.OnSelectionListener onSelectionListener2 = markingHelper2.LJIIZILJ;
                if (onSelectionListener2 != null && !onSelectionListener2.isEnableMarking(controller2.getCurrentPageData())) {
                    ReaderLog.i("业务不允许划线", new Object[0]);
                    return;
                }
                AbsFrameController controller3 = markingHelper2.LIZLLL.getController();
                if (controller3 == null || (iDragonPageLJII = markingHelper2.LJII(controller3, pointF)) == null) {
                    return;
                }
                ListProxy<IDragonLine> lineList = iDragonPageLJII.getLineList();
                for (int i4 = 0; i4 < lineList.size(); i4++) {
                    IDragonLine iDragonLine = lineList.get(i4);
                    if (iDragonLine.containsPointF(pointF.x, pointF.y) && (iDragonLine instanceof AbsMarkingLine)) {
                        AbsMarkingLine absMarkingLine = (AbsMarkingLine) iDragonLine;
                        if (!absMarkingLine.canMark()) {
                            return;
                        }
                        if (markingHelper2.LJIIZILJ != null) {
                            int charIndexForPoint = absMarkingLine.getCharIndexForPoint(pointF) + absMarkingLine.getStartOffsetInParagraph();
                            C2215661Bgv endpointByOffsetInPara = absMarkingLine.getEndpointByOffsetInPara(charIndexForPoint, true);
                            if (endpointByOffsetInPara != null && endpointByOffsetInPara.LIZ) {
                                MarkingInterval.Companion.getClass();
                                int i5 = endpointByOffsetInPara.LIZIZ;
                                int i6 = endpointByOffsetInPara.LIZJ;
                                int i7 = endpointByOffsetInPara.LIZLLL;
                                int i8 = endpointByOffsetInPara.LJ;
                                markingInterval = new MarkingInterval(i5, i6, i7, i5, i6, i7 + 1, i8, i8);
                            } else {
                                markingInterval = null;
                            }
                            TargetTextBlock targetTextBlock = new TargetTextBlock(absMarkingLine.getParentParagraph().getType(), absMarkingLine.getParentParagraph().getId(), charIndexForPoint, absMarkingLine.getParentParagraph().getId(), charIndexForPoint + 1, markingInterval);
                            ReaderLog.i("用户长按的位置：%s", targetTextBlock.toString());
                            markingHelper2.LJIJ = markingHelper2.LJIIZILJ.onStartMarking(absMarkingLine, targetTextBlock);
                        }
                        if (markingHelper2.LJIJ == null) {
                            SelectionConfig selectionConfig = new SelectionConfig();
                            selectionConfig.LIZ = true;
                            markingHelper2.LJIJ = selectionConfig;
                        }
                        MarkingInfo markingInfo = markingHelper2.LJIILLIIL;
                        float f = pointF.x;
                        if (markingHelper2.LJIILJJIL == markingHelper2.LJIIL) {
                            z = true;
                        } else {
                            z = false;
                        }
                        markingInfo.LJI = absMarkingLine.handleSelection(f, z);
                        markingHelper2.LJIJ.getClass();
                        markingHelper2.LJIJ.getClass();
                        StringBuilder sb = new StringBuilder();
                        ArrayList arrayList = new ArrayList();
                        markingHelper2.LIZ(absMarkingLine, 0, absMarkingLine.getText().length());
                        arrayList.add(absMarkingLine);
                        sb.append(absMarkingLine.getText());
                        int length = absMarkingLine.getText().length();
                        if ((absMarkingLine instanceof InterfaceC2215941BhN) && length == absMarkingLine.getText().length() && !((InterfaceC2215941BhN) absMarkingLine).isHyphen()) {
                            sb.append(" ");
                        }
                        AbsFrameController controller4 = markingHelper2.LIZLLL.getController();
                        if (controller4 != null) {
                            List allLines = PageExKt.getAllLines(ReaderCacheManager.Companion.getInstance(controller4.a).getPageList(iDragonPageLJII.getChapterId()), AbsMarkingLine.class);
                            if (allLines == null) {
                                ReaderLog.e("line list is null, chapterId is %s", iDragonPageLJII.getChapterId());
                            } else {
                                int iIndexOf = allLines.indexOf(absMarkingLine);
                                int index = absMarkingLine.getParentParagraph().getIndex();
                                for (int i9 = iIndexOf - 1; i9 >= 0; i9--) {
                                    AbsMarkingLine absMarkingLine2 = (AbsMarkingLine) allLines.get(i9);
                                    if (absMarkingLine2.getParentParagraph().getType() == absMarkingLine.getParentParagraph().getType() && absMarkingLine2.getParentParagraph().getIndex() == index) {
                                        markingHelper2.LIZ(absMarkingLine2, 0, absMarkingLine2.getText().length());
                                        arrayList.add(0, absMarkingLine2);
                                        if ((absMarkingLine2 instanceof InterfaceC2215941BhN) && !((InterfaceC2215941BhN) absMarkingLine2).isHyphen()) {
                                            sb.insert(0, " ");
                                        }
                                        sb.insert(0, absMarkingLine2.getText());
                                    }
                                }
                                for (int i10 = iIndexOf + 1; i10 < allLines.size(); i10++) {
                                    AbsMarkingLine absMarkingLine3 = (AbsMarkingLine) allLines.get(i10);
                                    if (absMarkingLine3.getParentParagraph().getIndex() == index) {
                                        markingHelper2.LIZ(absMarkingLine3, 0, absMarkingLine3.getText().length());
                                        arrayList.add(absMarkingLine3);
                                        sb.append(absMarkingLine3.getText());
                                        MarkingHelper.LIZIZ(sb, absMarkingLine3, absMarkingLine3.getText().length());
                                    }
                                }
                                MarkingInfo markingInfo2 = markingHelper2.LJIILLIIL;
                                markingInfo2.LIZJ = arrayList;
                                markingInfo2.LIZIZ = MarkingHelper.LJFF(sb);
                                ReaderLog.i("选中段落: %d, 总共%d行.", Integer.valueOf(index), Integer.valueOf(arrayList.size()));
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        List<AbsMarkingLine> listLJIIIZ = markingHelper2.LJIIIZ(markingHelper2.LJIILLIIL);
                        if (listLJIIIZ.isEmpty()) {
                            markingHelper2.LJIIZILJ();
                            return;
                        }
                        markingHelper2.LJIILLIIL.LJFF = listLJIIIZ;
                        AbsMarkingLine absMarkingLine4 = listLJIIIZ.get(0);
                        markingHelper2.LIZLLL.getContext();
                        if (absMarkingLine4 != null) {
                            ReaderLog.info("MarkingHelper", "选中段落，向前跨页", new Object[0]);
                            markingHelper2.LJIJ.getClass();
                            markingHelper2.LJIJ.getClass();
                            i = 1;
                            MarkingPointer markingPointer = new MarkingPointer(controller3.getClient(), absMarkingLine4, absMarkingLine4.getStartOffsetInParagraph(), true);
                            markingHelper2.LJIIL = markingPointer;
                            markingPointer.LIZLLL = absMarkingLine4;
                            markingHelper2.LJI(markingPointer);
                        } else {
                            i = 1;
                        }
                        AbsMarkingLine absMarkingLine5 = listLJIIIZ.get(listLJIIIZ.size() - i);
                        if (absMarkingLine5 != null) {
                            ReaderLog.info("MarkingHelper", "选中段落，向后跨页", new Object[0]);
                            markingHelper2.LJIJ.getClass();
                            markingHelper2.LJIJ.getClass();
                            MarkingPointer markingPointer2 = new MarkingPointer(controller3.getClient(), absMarkingLine5, absMarkingLine5.getEndOffsetInParagraph() + 1, false);
                            markingHelper2.LJIILIIL = markingPointer2;
                            markingPointer2.LIZLLL = absMarkingLine5;
                            markingHelper2.LJI(markingPointer2);
                        }
                        markingHelper2.LJIILLIIL.LIZ = iDragonPageLJII.getChapterId();
                        MarkingInfo markingInfo3 = markingHelper2.LJIILLIIL;
                        markingInfo3.LIZLLL = markingHelper2.LJIIL;
                        markingInfo3.LJ = markingHelper2.LJIILIIL;
                        markingHelper2.LJIIJJI();
                        markingHelper2.LJIIJJI = 1;
                        controller2.getClient().getPageDrawHelper().setMarkingDrawHelper(markingHelper2);
                        markingHelper2.LJIILL(markingHelper2.LJIIJJI);
                        return;
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "MarkingHelper_<init>_mHandler");
        this.LJJ = (HandlerC2216281Bhv) transmitHandler;
        this.LIZLLL = framePager;
        this.LJ = ViewConfiguration.get(context).getScaledTouchSlop();
        this.LIZ = ReaderUtils.dp2px(context, 15);
        this.LIZIZ = ReaderUtils.dp2px(context, 18);
    }

    public final void LJIILLIIL(IDragonPage iDragonPage, boolean z) {
        AbsFrameController controller = this.LIZLLL.getController();
        if (controller != null && controller.isClientAvailable()) {
            OnSelectionListener onSelectionListener = this.LJIIZILJ;
            if (onSelectionListener != null && !onSelectionListener.canScroll(this.LJIILLIIL, controller.getCurrentPageData(), iDragonPage)) {
                LJIJ();
                return;
            }
            if (!this.LJJI) {
                this.LJJI = true;
                if (this.LJJIFFI == null) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.LJJIFFI = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.setRepeatCount(-1);
                }
                this.LJJIFFI.removeAllUpdateListeners();
                this.LJJIFFI.addUpdateListener(new AUListenerS40S0110000_47(this, z, 1));
                this.LJJIFFI.start();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.dragon.reader.lib.parserlevel.model.page.IDragonPage r12, android.graphics.PointF r13) {
        /*
            r11 = this;
            int r2 = r11.LJIIJJI
            r0 = 2
            r1 = 0
            r7 = 1
            if (r2 == r0) goto L19
            if (r2 == r7) goto L19
            r0 = 3
            if (r2 != r0) goto L18
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r1 = "MarkingHelper"
            java.lang.String r0 = "没有拖动指针，取消划线模式"
            com.dragon.reader.lib.util.ReaderLog.info(r1, r0, r2)
            r11.LJIIZILJ()
        L18:
            return
        L19:
            com.dragon.reader.lib.pager.FramePager r0 = r11.LIZLLL
            com.dragon.reader.lib.pager.AbsFrameController r1 = r0.getController()
            com.dragon.reader.lib.marking.MarkingPointer r0 = r11.LJIILJJIL
            if (r0 == 0) goto L8e
            if (r1 == 0) goto L8e
            boolean r0 = r1.isClientAvailable()
            if (r0 == 0) goto L8e
            com.dragon.reader.lib.utils.ListProxy r6 = r12.getLineList()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.dragon.reader.lib.marking.MarkingInfo r0 = r11.LJIILLIIL
            if (r0 == 0) goto L3f
            java.util.List<com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine> r0 = r0.LJFF
            if (r0 == 0) goto L3f
            r1.addAll(r0)
        L3f:
            r5 = 0
            r4 = 0
            r10 = 1
        L42:
            int r0 = r6.size()
            if (r4 >= r0) goto L8b
            java.lang.Object r0 = r6.get(r4)
            boolean r0 = r0 instanceof com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
            if (r0 == 0) goto Lbf
            java.lang.Object r3 = r6.get(r4)
            com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine r3 = (com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine) r3
            boolean r0 = r3.canMark()
            if (r0 == 0) goto Lbf
            com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph r0 = r3.getParentParagraph()
            com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph$Type r1 = r0.getType()
            com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph$Type r0 = com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph.Type.PARAGRAPH
            if (r1 != r0) goto Lbf
            if (r10 == 0) goto L77
            float r1 = r13.y
            android.graphics.RectF r0 = r3.getRectF()
            float r0 = r0.top
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L8a
            r10 = 0
        L77:
            int r0 = r6.size()
            int r0 = r0 - r7
            if (r4 != r0) goto L8f
            float r1 = r13.y
            android.graphics.RectF r0 = r3.getRectF()
            float r0 = r0.bottom
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L8f
        L8a:
            r5 = r3
        L8b:
            r11.LJIIJ(r12, r5)
        L8e:
            return
        L8f:
            android.graphics.RectF r1 = r3.getRectF()
            android.graphics.RectF r9 = r11.LJII
            float r8 = r1.top
            com.dragon.reader.lib.parserlevel.model.Margin r0 = com.dragon.reader.lib.parserlevel.model.Margin.TOP
            float r0 = r3.getMargin(r0)
            float r8 = r8 - r0
            com.dragon.reader.lib.pager.FramePager r0 = r11.LIZLLL
            int r0 = r0.getWidth()
            float r2 = (float) r0
            float r1 = r1.bottom
            com.dragon.reader.lib.parserlevel.model.Margin r0 = com.dragon.reader.lib.parserlevel.model.Margin.BOTTOM
            float r0 = r3.getMargin(r0)
            float r1 = r1 + r0
            r0 = 0
            r9.set(r0, r8, r2, r1)
            android.graphics.RectF r2 = r11.LJII
            float r1 = r13.x
            float r0 = r13.y
            boolean r0 = r2.contains(r1, r0)
            if (r0 == 0) goto Lc2
            r5 = r3
        Lbf:
            int r4 = r4 + 1
            goto L42
        Lc2:
            if (r5 == 0) goto Lbf
            goto L8b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.lib.marking.MarkingHelper.LIZLLL(com.dragon.reader.lib.parserlevel.model.page.IDragonPage, android.graphics.PointF):void");
    }

    public final void LJIIJ(IDragonPage iDragonPage, AbsMarkingLine absMarkingLine) {
        MarkingPointer markingPointer;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        MarkingPointer markingPointer2 = this.LJIIL;
        if (markingPointer2 != null && this.LJIILIIL != null && (markingPointer = this.LJIILJJIL) != null && absMarkingLine != null) {
            float f = this.LJIIIZ.x;
            if (markingPointer == markingPointer2) {
                z = true;
            } else {
                z = false;
            }
            SelectPointInfo selectPointInfoHandleSelection = absMarkingLine.handleSelection(f, z);
            if (selectPointInfoHandleSelection != null) {
                MarkingPointer markingPointer3 = this.LJIILJJIL;
                MarkingPointer markingPointer4 = this.LJIIL;
                if (markingPointer3 == markingPointer4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if (selectPointInfoHandleSelection.LIZJ == this.LJIILIIL.LJI.getParentParagraph().getIndex() && selectPointInfoHandleSelection.LJ == this.LJIILIIL.LJ) {
                        ReaderLog.d("指针不能选中同一个位置", new Object[0]);
                        return;
                    }
                } else if (selectPointInfoHandleSelection.LIZJ == markingPointer4.LJI.getParentParagraph().getIndex() && selectPointInfoHandleSelection.LJ == this.LJIIL.LJ) {
                    ReaderLog.d("指针不能选中同一个位置", new Object[0]);
                    return;
                }
                MarkingPointer markingPointer5 = this.LJIILJJIL;
                markingPointer5.LJI = absMarkingLine;
                markingPointer5.LIZLLL = absMarkingLine;
                float f2 = selectPointInfoHandleSelection.LIZ;
                float f3 = selectPointInfoHandleSelection.LIZIZ;
                markingPointer5.LIZ = f2;
                markingPointer5.LIZIZ = f3;
                markingPointer5.LJ = selectPointInfoHandleSelection.LJ;
                markingPointer5.LIZJ = selectPointInfoHandleSelection.LIZLLL;
                LJI(markingPointer5);
                MarkingPointer markingPointer6 = this.LJIIL;
                if (markingPointer6 != null && this.LJIILIIL != null) {
                    int index = markingPointer6.LJI.getParentParagraph().getIndex();
                    int index2 = this.LJIILIIL.LJI.getParentParagraph().getIndex();
                    if (index > index2 || (index == index2 && this.LJIIL.LJ > this.LJIILIIL.LJ)) {
                        z3 = true;
                        MarkingPointer markingPointer7 = this.LJIILJJIL;
                        MarkingPointer markingPointer8 = this.LJIIL;
                        if (markingPointer7 == markingPointer8) {
                            this.LJIIL = this.LJIILIIL;
                            this.LJIILIIL = markingPointer7;
                            this.LJIILJJIL = markingPointer7;
                        } else {
                            this.LJIILIIL = markingPointer8;
                            this.LJIIL = markingPointer7;
                            this.LJIILJJIL = markingPointer7;
                        }
                        MarkingInfo markingInfo = this.LJIILLIIL;
                        markingInfo.LIZLLL = this.LJIIL;
                        markingInfo.LJ = this.LJIILIIL;
                    } else {
                        z3 = false;
                    }
                    MarkingPointer markingPointer9 = this.LJIILJJIL;
                    MarkingPointer markingPointer10 = this.LJIIL;
                    if (markingPointer9 == markingPointer10) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    AbsMarkingLine absMarkingLine2 = markingPointer10.LJI;
                    if (markingPointer10.LJ > absMarkingLine2.getEndOffsetInParagraph()) {
                        AbsMarkingLine absMarkingLineLIZ = LineUtils.LIZ(absMarkingLine2, absMarkingLine2.parentPage.getLineList());
                        if (absMarkingLineLIZ == null) {
                            absMarkingLineLIZ = LineUtils.LIZ(absMarkingLine2, LJIIIIZZ(absMarkingLine2.parentPage.getChapterId()));
                        }
                        if (absMarkingLineLIZ != null) {
                            RectF renderRectF = absMarkingLineLIZ.getRenderRectF();
                            MarkingPointer markingPointer11 = new MarkingPointer(this.LIZLLL.getContext(), absMarkingLineLIZ, absMarkingLineLIZ.getStartOffsetInParagraph(), renderRectF.left, renderRectF.top, absMarkingLineLIZ.getMarkingHeight(this.LIZLLL.getController().a));
                            this.LJIIL = markingPointer11;
                            if (z4) {
                                this.LJIILJJIL = markingPointer11;
                            }
                            this.LJIILLIIL.LIZLLL = markingPointer11;
                        } else {
                            this.LJIIL.LJ = absMarkingLine2.getEndOffsetInParagraph();
                            this.LJIIL.LIZ = absMarkingLine2.getCharXByCharIndex(Math.max(0, this.LJIIL.LJ - absMarkingLine2.getStartOffsetInParagraph()));
                        }
                    }
                    MarkingPointer markingPointer12 = this.LJIILIIL;
                    AbsMarkingLine absMarkingLine3 = markingPointer12.LJI;
                    if (markingPointer12.LJ <= absMarkingLine3.getStartOffsetInParagraph()) {
                        AbsMarkingLine absMarkingLineLIZIZ = LineUtils.LIZIZ(absMarkingLine3, absMarkingLine3.parentPage.getLineList());
                        if (absMarkingLineLIZIZ == null && (absMarkingLineLIZIZ = LineUtils.LIZIZ(absMarkingLine3, LJIIIIZZ(absMarkingLine3.parentPage.getChapterId()))) == null) {
                            if (absMarkingLine3.getText().length() > 0) {
                                this.LJIILIIL.LJ = absMarkingLine3.getStartOffsetInParagraph() + 1;
                                this.LJIILIIL.LIZ = absMarkingLine3.getCharXByCharIndex(1);
                            }
                        } else {
                            MarkingPointer markingPointer13 = new MarkingPointer(this.LIZLLL.getController().getClient(), absMarkingLineLIZIZ, absMarkingLineLIZIZ.getEndOffsetInParagraph() + 1, false);
                            this.LJIILIIL = markingPointer13;
                            if (!z4) {
                                this.LJIILJJIL = markingPointer13;
                            }
                            this.LJIILLIIL.LJ = markingPointer13;
                        }
                    }
                    if (z3) {
                        LJI(this.LJIIL);
                        LJI(this.LJIILIIL);
                    }
                }
                String chapterId = iDragonPage.getChapterId();
                Iterator it = ((ArrayList) this.LJIILLIIL.LIZJ).iterator();
                while (it.hasNext()) {
                    AbsMarkingLine absMarkingLine4 = (AbsMarkingLine) it.next();
                    absMarkingLine4.removeCustomAttrsRange(ReaderMarkingSpan.class, 0, absMarkingLine4.getText().length());
                }
                ArrayList arrayList = new ArrayList();
                AbsFrameController controller = this.LIZLLL.getController();
                if (controller != null) {
                    List allLines = PageExKt.getAllLines(ReaderCacheManager.Companion.getInstance(controller.a).getPageList(chapterId), AbsMarkingLine.class);
                    if (ListUtils.isEmpty(allLines)) {
                        ReaderLog.e("line list is null, chapterId is %s", chapterId);
                    } else {
                        AbsMarkingLine absMarkingLine5 = this.LJIIL.LJI;
                        AbsMarkingLine absMarkingLine6 = this.LJIILIIL.LJI;
                        int iIndexOf = allLines.indexOf(absMarkingLine5);
                        int iIndexOf2 = allLines.indexOf(absMarkingLine6);
                        StringBuilder sb = new StringBuilder();
                        if (iIndexOf == iIndexOf2) {
                            if (absMarkingLine5.canMark()) {
                                int startOffsetInParagraph = this.LJIIL.LJ - absMarkingLine5.getStartOffsetInParagraph();
                                int startOffsetInParagraph2 = this.LJIILIIL.LJ - absMarkingLine6.getStartOffsetInParagraph();
                                LIZ(absMarkingLine5, startOffsetInParagraph, startOffsetInParagraph2);
                                arrayList.add(absMarkingLine5);
                                LIZJ(sb, absMarkingLine5, startOffsetInParagraph, startOffsetInParagraph2);
                            }
                        } else {
                            int startOffsetInParagraph3 = this.LJIIL.LJ - absMarkingLine5.getStartOffsetInParagraph();
                            int length = absMarkingLine5.getText().length();
                            if (absMarkingLine5.canMark()) {
                                LIZ(absMarkingLine5, startOffsetInParagraph3, length);
                                arrayList.add(absMarkingLine5);
                                LIZJ(sb, absMarkingLine5, startOffsetInParagraph3, length);
                            }
                            for (int i = iIndexOf + 1; i < iIndexOf2; i++) {
                                AbsMarkingLine absMarkingLine7 = (AbsMarkingLine) allLines.get(i);
                                if (absMarkingLine7 != null && absMarkingLine7.canMark()) {
                                    arrayList.add(absMarkingLine7);
                                    LIZ(absMarkingLine7, 0, absMarkingLine7.getText().length());
                                    sb.append(absMarkingLine7.getText());
                                    LIZIZ(sb, absMarkingLine7, absMarkingLine7.getText().length());
                                }
                            }
                            if (absMarkingLine6.canMark()) {
                                arrayList.add(absMarkingLine6);
                                int startOffsetInParagraph4 = this.LJIILIIL.LJ - absMarkingLine6.getStartOffsetInParagraph();
                                LIZ(absMarkingLine6, 0, startOffsetInParagraph4);
                                LIZJ(sb, absMarkingLine6, 0, startOffsetInParagraph4);
                            }
                        }
                        MarkingInfo markingInfo2 = this.LJIILLIIL;
                        markingInfo2.LIZJ = arrayList;
                        markingInfo2.LJFF = LJIIIZ(markingInfo2);
                        this.LJIILLIIL.LIZIZ = LJFF(sb);
                    }
                }
            }
            LJIIJJI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(StringBuilder sb, AbsMarkingLine absMarkingLine, int i) {
        if ((absMarkingLine instanceof InterfaceC2215941BhN) && i == absMarkingLine.getText().length() && !((InterfaceC2215941BhN) absMarkingLine).isHyphen()) {
            sb.append(" ");
        } else {
            if (!absMarkingLine.isParagraphLastLine()) {
                return;
            }
            sb.append("\n");
        }
    }

    public final void LIZ(AbsMarkingLine absMarkingLine, int i, int i2) {
        ReaderClient client;
        int iMin = Math.min(i2, absMarkingLine.getText().length());
        if (i >= 0 && i < iMin) {
            FramePager framePager = this.LIZLLL;
            if (framePager != null && framePager.getController() != null) {
                client = this.LIZLLL.getController().getClient();
            } else {
                client = null;
            }
            absMarkingLine.addCustomAttrsRange(client, new ReaderMarkingSpan(), new DragonIntRange(i, iMin));
            return;
        }
        ReaderLog.LIZ(5, "MarkingHelper", "invalid span(%d, %d): %s", Integer.valueOf(i), Integer.valueOf(iMin), absMarkingLine.getText());
    }

    public final void LJIILJJIL(Canvas canvas, IDragonPage iDragonPage, Paint paint, int i) {
        MarkingPointer markingPointer = this.LJIIL;
        if (markingPointer != null && this.LJIILIIL != null) {
            markingPointer.LIZIZ(iDragonPage, canvas, paint, true, i);
            this.LJIILIIL.LIZIZ(iDragonPage, canvas, paint, false, i);
        }
    }

    public static void LIZJ(StringBuilder sb, AbsMarkingLine absMarkingLine, int i, int i2) {
        if (i >= 0 && i2 <= absMarkingLine.getText().length() && i < i2) {
            sb.append(absMarkingLine.getText().toString().subSequence(i, i2));
            LIZIZ(sb, absMarkingLine, i2);
        } else {
            ReaderLog.LIZ(5, "MarkingHelper", "invalid text(%d, %d): %s", Integer.valueOf(i), Integer.valueOf(i2), absMarkingLine.getText());
        }
    }
}
