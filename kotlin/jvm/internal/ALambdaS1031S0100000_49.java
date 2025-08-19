package kotlin.jvm.internal;

import X.AbstractC2271651Dp2;
import X.C1323904zy;
import X.C19904312nW;
import X.C2271431Dog;
import X.C2271561Dot;
import X.C2271641Dp1;
import X.C2271711Dp8;
import X.C2271741DpB;
import X.C2271821DpJ;
import X.InterfaceC1334500kir;
import X.InterfaceC2271681Dp5;
import X.InterfaceC2271691Dp6;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.android.livesdk.asr.GiftSpeechSdkManager;
import com.bytedance.ies.xelement.LynxVideoManager;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatVideoManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.widget.CommonLoadingStatusView;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.ECVideoDoubleFeedDetailFragment;
import com.ss.android.ugc.aweme.visionsearch.api.IAdaptUiApi;
import com.ss.android.ugc.aweme.visionsearch.model.data.PageModel;
import com.ss.android.ugc.aweme.visionsearch.model.data.Room;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.PageFragmentViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class ALambdaS1031S0100000_49 extends Lambda implements Function3 {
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
    public ALambdaS1031S0100000_49(ECVideoDoubleFeedDetailFragment eCVideoDoubleFeedDetailFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = eCVideoDoubleFeedDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1031S0100000_49(C2271741DpB c2271741DpB, int i) {
        super(3);
        this.$t = i;
        this.l0 = c2271741DpB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1031S0100000_49(LynxVideoManagerLite lynxVideoManagerLite, int i) {
        super(3);
        this.$t = i;
        this.l0 = lynxVideoManagerLite;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1031S0100000_49(LuckyCatVideoManager luckyCatVideoManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = luckyCatVideoManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1031S0100000_49(LynxVideoManager lynxVideoManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = lynxVideoManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1031S0100000_49(GiftSpeechSdkManager giftSpeechSdkManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = giftSpeechSdkManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1031S0100000_49 aLambdaS1031S0100000_49, Object obj, Object obj2, Object obj3) {
        byte[] data = (byte[]) obj;
        ((Number) obj2).intValue();
        ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter(data, "data");
        ((GiftSpeechSdkManager) aLambdaS1031S0100000_49.l0).LIZJ("feedAudioData", new ALambdaS933S0100000_49(data, 105), false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1031S0100000_49 aLambdaS1031S0100000_49, Object obj, Object obj2, Object obj3) {
        DoubleFeedAdapter doubleFeedAdapter;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (((ECVideoDoubleFeedDetailFragment) aLambdaS1031S0100000_49.l0).uV().k) {
            ECVideoDoubleFeedDetailFragment eCVideoDoubleFeedDetailFragment = (ECVideoDoubleFeedDetailFragment) aLambdaS1031S0100000_49.l0;
            if (zBooleanValue2) {
                CommonLoadingStatusView commonLoadingStatusView = eCVideoDoubleFeedDetailFragment.g;
                if (commonLoadingStatusView != null) {
                    commonLoadingStatusView.LIZ();
                }
                CommonLoadingStatusView commonLoadingStatusView2 = eCVideoDoubleFeedDetailFragment.g;
                if (commonLoadingStatusView2 != null) {
                    commonLoadingStatusView2.setVisibility(0);
                    commonLoadingStatusView2.setECStatus(0);
                }
            } else {
                CommonLoadingStatusView commonLoadingStatusView3 = eCVideoDoubleFeedDetailFragment.g;
                if (commonLoadingStatusView3 != null) {
                    commonLoadingStatusView3.LIZ();
                }
            }
        } else if (zBooleanValue2) {
            DoubleFeedAdapter doubleFeedAdapter2 = ((ECVideoDoubleFeedDetailFragment) aLambdaS1031S0100000_49.l0).e;
            if (doubleFeedAdapter2 != null) {
                doubleFeedAdapter2.showLoadMoreLoading();
            }
        } else {
            DoubleFeedAdapter doubleFeedAdapter3 = ((ECVideoDoubleFeedDetailFragment) aLambdaS1031S0100000_49.l0).e;
            if (doubleFeedAdapter3 != null) {
                doubleFeedAdapter3.resetLoadMoreState();
            }
            if (!zBooleanValue && (doubleFeedAdapter = ((ECVideoDoubleFeedDetailFragment) aLambdaS1031S0100000_49.l0).e) != null) {
                doubleFeedAdapter.LLLLLLLLLL();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS1031S0100000_49 r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            java.lang.String r4 = (java.lang.String) r4
            java.util.Map r5 = (java.util.Map) r5
            X.1GrH r6 = (X.AbstractC2349481GrH) r6
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "<anonymous parameter 2>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            int r0 = r4.hashCode()
            java.lang.String r1 = "error"
            switch(r0) {
                case -2068899678: goto L6b;
                case -1581427716: goto L76;
                case -1433717972: goto L81;
                case -1349867671: goto L8c;
                case -1340212393: goto L95;
                case -1138330660: goto La0;
                case -1013054029: goto Lac;
                case 30726275: goto Lb8;
                case 238891984: goto Lc4;
                case 569577765: goto Lce;
                case 1492186070: goto Lda;
                default: goto L23;
            }
        L23:
            java.lang.String r1 = ""
        L25:
            r5 = r2
        L26:
            java.lang.Object r0 = r3.l0
            com.bytedance.ies.xelement.LynxVideoManager r0 = (com.bytedance.ies.xelement.LynxVideoManager) r0
            com.lynx.tasm.behavior.LynxContext r0 = r0.getLynxContext()
            if (r0 == 0) goto Le9
            com.lynx.tasm.EventEmitter r4 = r0.getEventEmitter()
            if (r4 == 0) goto Le9
            int r0 = r1.length()
            if (r0 <= 0) goto Le9
            java.lang.Object r0 = r3.l0
            com.bytedance.ies.xelement.LynxVideoManager r0 = (com.bytedance.ies.xelement.LynxVideoManager) r0
            com.lynx.tasm.event.LynxDetailEvent r3 = new com.lynx.tasm.event.LynxDetailEvent
            int r0 = r0.getSign()
            r3.<init>(r0, r1)
            java.util.Set r0 = r5.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L51:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Le6
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            r3.addDetail(r1, r0)
            goto L51
        L6b:
            java.lang.String r0 = "onZoomChange"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r1 = "fullscreenchange"
            goto L26
        L76:
            java.lang.String r0 = "onProgressChange"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r1 = "timeupdate"
            goto L26
        L81:
            java.lang.String r0 = "onCompleted"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r1 = "ended"
            goto L26
        L8c:
            java.lang.String r0 = "onError"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L25
            goto L23
        L95:
            java.lang.String r0 = "onPause"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r1 = "pause"
            goto L25
        La0:
            java.lang.String r0 = "onFirstFrame"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r1 = "firstframe"
            goto L26
        Lac:
            java.lang.String r0 = "onPlay"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r1 = "play"
            goto L25
        Lb8:
            java.lang.String r0 = "onBuffering"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r1 = "bufferingchange"
            goto L26
        Lc4:
            java.lang.String r0 = "onPlayFailed"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L25
            goto L23
        Lce:
            java.lang.String r0 = "onDeviceChange"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r1 = "devicechange"
            goto L26
        Lda:
            java.lang.String r0 = "onSeeked"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r1 = "seek"
            goto L26
        Le6:
            r4.sendCustomEvent(r3)
        Le9:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1031S0100000_49.invoke$1(kotlin.jvm.internal.ALambdaS1031S0100000_49, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS1031S0100000_49 r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1031S0100000_49.invoke$2(kotlin.jvm.internal.ALambdaS1031S0100000_49, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS1031S0100000_49 r5, java.lang.Object r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            java.lang.String r6 = (java.lang.String) r6
            java.util.Map r7 = (java.util.Map) r7
            com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate r8 = (com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate) r8
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            int r0 = r6.hashCode()
            java.lang.String r1 = "error"
            switch(r0) {
                case -2068899678: goto L5c;
                case -1581427716: goto L67;
                case -1433717972: goto L72;
                case -1349867671: goto L7d;
                case -1340212393: goto L86;
                case -1138330660: goto L91;
                case -1124640604: goto L9d;
                case -1013054029: goto La9;
                case 30726275: goto Lb5;
                case 238891984: goto Lc1;
                case 569577765: goto Lcb;
                case 987341908: goto Ld7;
                case 1492186070: goto Le3;
                default: goto L14;
            }
        L14:
            java.lang.String r1 = ""
        L16:
            r7 = r2
        L17:
            java.lang.Object r0 = r5.l0
            com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatVideoManager r0 = (com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatVideoManager) r0
            com.lynx.tasm.behavior.LynxContext r0 = r0.getLynxContext()
            if (r0 == 0) goto Lf2
            com.lynx.tasm.EventEmitter r4 = r0.getEventEmitter()
            if (r4 == 0) goto Lf2
            int r0 = r1.length()
            if (r0 <= 0) goto Lf2
            com.lynx.tasm.event.LynxDetailEvent r3 = new com.lynx.tasm.event.LynxDetailEvent
            java.lang.Object r0 = r5.l0
            com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatVideoManager r0 = (com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatVideoManager) r0
            int r0 = r0.getSign()
            r3.<init>(r0, r1)
            java.util.Set r0 = r7.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L42:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lef
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            r3.addDetail(r1, r0)
            goto L42
        L5c:
            java.lang.String r0 = "onZoomChange"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "fullscreenchange"
            goto L17
        L67:
            java.lang.String r0 = "onProgressChange"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "timeupdate"
            goto L17
        L72:
            java.lang.String r0 = "onCompleted"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "ended"
            goto L17
        L7d:
            java.lang.String r0 = "onError"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L14
            goto L16
        L86:
            java.lang.String r0 = "onPause"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "pause"
            goto L16
        L91:
            java.lang.String r0 = "onFirstFrame"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "firstframe"
            goto L17
        L9d:
            java.lang.String r0 = "onDisAppear"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "disappear"
            goto L17
        La9:
            java.lang.String r0 = "onPlay"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "play"
            goto L16
        Lb5:
            java.lang.String r0 = "onBuffering"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "bufferingchange"
            goto L17
        Lc1:
            java.lang.String r0 = "onPlayFailed"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L14
            goto L16
        Lcb:
            java.lang.String r0 = "onDeviceChange"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "devicechange"
            goto L17
        Ld7:
            java.lang.String r0 = "onAppear"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "appear"
            goto L17
        Le3:
            java.lang.String r0 = "onSeeked"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "seek"
            goto L17
        Lef:
            r4.sendCustomEvent(r3)
        Lf2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1031S0100000_49.invoke$3(kotlin.jvm.internal.ALambdaS1031S0100000_49, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v57, types: [X.1Dp7] */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1031S0100000_49 aLambdaS1031S0100000_49, Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        int i;
        int size;
        List listSubList;
        int size2;
        View view = (View) obj;
        AbstractC2271651Dp2 data = (AbstractC2271651Dp2) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(data, "data");
        C2271741DpB c2271741DpB = (C2271741DpB) aLambdaS1031S0100000_49.l0;
        if (!c2271741DpB.f4747t) {
            c2271741DpB.f4747t = true;
        } else if (!C1323904zy.LIZ(view) && (data instanceof C2271641Dp1)) {
            final C2271741DpB c2271741DpB2 = (C2271741DpB) aLambdaS1031S0100000_49.l0;
            C2271641Dp1 c2271641Dp1 = (C2271641Dp1) data;
            C2271711Dp8 c2271711Dp8 = c2271741DpB2.e;
            int i2 = 0;
            if (c2271711Dp8 != null) {
                Iterator<T> it = c2271711Dp8.c.subList(0, iIntValue).iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } else {
                iIntValue = 0;
            }
            PageModel pageModel = ((C2271741DpB) aLambdaS1031S0100000_49.l0).o;
            if (pageModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPageModel");
                pageModel = null;
            }
            String pageFrom = pageModel.getPageFrom();
            if (c2271741DpB2.getContext() != null) {
                if (C2271821DpJ.LIZ().LIZ() == IAdaptUiApi.APP.ttmain) {
                    PageFragmentViewModel pageFragmentViewModel = c2271741DpB2.g;
                    if (pageFragmentViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        pageFragmentViewModel = null;
                    }
                    C2271561Dot c2271561Dot = pageFragmentViewModel.a;
                    c2271561Dot.getClass();
                    if (C2271431Dog.LIZJ().size() == 0) {
                        listSubList = new ArrayList();
                    } else {
                        if (iIntValue >= C2271431Dog.LIZJ().size()) {
                            size2 = iIntValue;
                        } else {
                            size2 = iIntValue + 5;
                            if (size2 >= C2271431Dog.LIZJ().size()) {
                                size2 = C2271431Dog.LIZJ().size();
                            }
                        }
                        if (iIntValue >= 0) {
                            i2 = iIntValue;
                        }
                        if (size2 > C2271431Dog.LIZJ().size()) {
                            size2 = C2271431Dog.LIZJ().size();
                        }
                        if (i2 > size2) {
                            listSubList = new ArrayList();
                        } else {
                            c2271561Dot.LJIIIIZZ = i2;
                            c2271561Dot.LJIIIZ = size2;
                            listSubList = C2271431Dog.LIZJ().subList(i2, size2);
                        }
                    }
                } else {
                    PageFragmentViewModel pageFragmentViewModel2 = c2271741DpB2.g;
                    if (pageFragmentViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        pageFragmentViewModel2 = null;
                    }
                    C2271561Dot c2271561Dot2 = pageFragmentViewModel2.a;
                    c2271561Dot2.getClass();
                    if (C2271431Dog.LIZJ().size() == 0) {
                        listSubList = new ArrayList();
                    } else {
                        if (iIntValue < 5) {
                            i = 0;
                        } else {
                            i = iIntValue - 5;
                        }
                        if (iIntValue >= C2271431Dog.LIZJ().size()) {
                            size = iIntValue;
                        } else {
                            size = iIntValue + 5;
                            if (size >= C2271431Dog.LIZJ().size()) {
                                size = C2271431Dog.LIZJ().size();
                            }
                        }
                        if (i >= 0) {
                            i2 = i;
                        }
                        if (size > C2271431Dog.LIZJ().size()) {
                            size = C2271431Dog.LIZJ().size();
                        }
                        c2271561Dot2.LJIIIIZZ = i2;
                        c2271561Dot2.LJIIIZ = size;
                        if (i2 > size) {
                            listSubList = new ArrayList();
                        } else {
                            listSubList = C2271431Dog.LIZJ().subList(i2, size);
                        }
                    }
                }
                String resultId = String.valueOf(c2271641Dp1.LIZIZ.getId());
                PageModel pageModel2 = c2271741DpB2.o;
                if (pageModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPageModel");
                    pageModel2 = null;
                }
                String searchId = pageModel2.getSearchId();
                PageModel pageModel3 = c2271741DpB2.o;
                if (pageModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPageModel");
                    pageModel3 = null;
                }
                String sessionId = pageModel3.getSessionId();
                Intrinsics.checkNotNullParameter(resultId, "resultId");
                Intrinsics.checkNotNullParameter(searchId, "searchId");
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                InterfaceC2271681Dp5 interfaceC2271681Dp5LJFF = C2271821DpJ.LJFF();
                C19904312nW c19904312nW = new C19904312nW();
                c19904312nW.LIZJ("result_type", "live_ing");
                c19904312nW.LIZJ("result_id", resultId);
                c19904312nW.LIZ(iIntValue, "index");
                c19904312nW.LIZJ("search_id", searchId);
                c19904312nW.LIZJ("vs_session_id", sessionId);
                C2271821DpJ.LIZ().LJFF();
                c19904312nW.LIZJ("vs_entrance_type", "trending_line");
                c19904312nW.LIZJ("button_type", "click_info");
                Map<String, String> map = c19904312nW.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                interfaceC2271681Dp5LJFF.onEventV3("visual_search_result_click", map);
                C2271821DpJ.LIZ().LJFF();
                PageModel pageModel4 = c2271741DpB2.o;
                if (pageModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPageModel");
                    pageModel4 = null;
                }
                String queryId = pageModel4.getQueryId();
                if (queryId == null) {
                    queryId = "";
                }
                PageModel pageModel5 = c2271741DpB2.o;
                if (pageModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPageModel");
                    pageModel5 = null;
                }
                final String searchId2 = pageModel5.getSearchId();
                PageModel pageModel6 = c2271741DpB2.o;
                if (pageModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPageModel");
                    pageModel6 = null;
                }
                final String sessionId2 = pageModel6.getSessionId();
                if (C2271821DpJ.LJIIIIZZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("routerApi");
                }
                InterfaceC2271691Dp6 interfaceC2271691Dp6 = C2271821DpJ.LJIIIIZZ;
                InterfaceC2271691Dp6 interfaceC2271691Dp62 = interfaceC2271691Dp6;
                if (interfaceC2271691Dp6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("routerApi");
                    interfaceC2271691Dp62 = 0;
                }
                Context context = c2271741DpB2.getContext();
                Intrinsics.checkNotNull(context);
                String strValueOf = String.valueOf(c2271641Dp1.LIZIZ.getId());
                PageModel pageModel7 = c2271741DpB2.o;
                if (pageModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPageModel");
                    pageModel7 = null;
                }
                String sessionId3 = pageModel7.getSessionId();
                c2271741DpB2.getResources().getString(R.string.__res_0x7f11750c);
                PageModel pageModel8 = c2271741DpB2.o;
                if (pageModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPageModel");
                    pageModel8 = null;
                }
                String awemeId = pageModel8.getAwemeId();
                PageFragmentViewModel pageFragmentViewModel3 = c2271741DpB2.g;
                if (pageFragmentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    pageFragmentViewModel3 = null;
                }
                interfaceC2271691Dp62.LIZIZ(context, listSubList, strValueOf, searchId2, "trending_line", sessionId3, pageFrom, awemeId, pageFragmentViewModel3.a, view, new InterfaceC1334500kir() { // from class: X.1Dp7
                    @Override // X.InterfaceC1334500kir
                    public final void LIZ(String videoId) {
                        Intrinsics.checkNotNullParameter(videoId, "videoId");
                        c2271741DpB2.onVideoEvent(videoId, sessionId2, searchId2);
                    }
                });
                PageFragmentViewModel pageFragmentViewModel4 = c2271741DpB2.g;
                if (pageFragmentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    pageFragmentViewModel4 = null;
                }
                pageFragmentViewModel4.a.LIZIZ = c2271741DpB2.d;
                PageModel pageModel9 = c2271741DpB2.o;
                if (pageModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPageModel");
                    pageModel9 = null;
                }
                String searchId3 = pageModel9.getSearchId();
                PageModel pageModel10 = c2271741DpB2.o;
                if (pageModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPageModel");
                    pageModel10 = null;
                }
                String sessionId4 = pageModel10.getSessionId();
                PageModel pageModel11 = c2271741DpB2.o;
                if (pageModel11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPageModel");
                    pageModel11 = null;
                }
                String vsGroupId = pageModel11.getAwemeId();
                Intrinsics.checkNotNullParameter(searchId3, "searchId");
                Intrinsics.checkNotNullParameter(sessionId4, "sessionId");
                Intrinsics.checkNotNullParameter(vsGroupId, "vsGroupId");
                Room room = c2271641Dp1.LIZIZ;
                InterfaceC2271681Dp5 interfaceC2271681Dp5LJFF2 = C2271821DpJ.LJFF();
                C19904312nW c19904312nW2 = new C19904312nW();
                c19904312nW2.LIZJ("enter_from", "visual_search_result");
                c19904312nW2.LIZIZ(room.getId(), "group_id");
                c19904312nW2.LIZ(c2271641Dp1.LIZJ, "src_index");
                c19904312nW2.LIZ(c2271641Dp1.LIZLLL, "src_order");
                c19904312nW2.LIZJ("src_query_id", queryId);
                c19904312nW2.LIZJ("src_search_id", searchId3);
                c19904312nW2.LIZJ("vs_session_id", sessionId4);
                C2271821DpJ.LIZ().LJFF();
                c19904312nW2.LIZJ("vs_entrance_type", "trending_line");
                c19904312nW2.LIZIZ(room.getId(), "result_id");
                c19904312nW2.LIZJ("search_id", searchId3);
                c19904312nW2.LIZJ("vs_group_id", vsGroupId);
                Map<String, String> map2 = c19904312nW2.LIZ;
                Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
                interfaceC2271681Dp5LJFF2.onEventV3("feed_enter", map2);
            }
        }
        return Unit.INSTANCE;
    }
}
