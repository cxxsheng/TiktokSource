package com.ss.android.ugc.aweme.comment.keyboard.refactor.images;

import X.C0URJ;
import X.C1036380cy1;
import X.C1036920cyt;
import X.C1036960cyx;
import X.C1046240dDv;
import X.C1046250dDw;
import X.C1054440dR9;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1061010dbk;
import X.C1061020dbl;
import X.C1421605ad;
import X.C2007707my;
import X.C405020Fnd;
import X.InterfaceC1036390cy2;
import X.InterfaceC1036970cyy;
import X.InterfaceC1038780d1t;
import X.InterfaceC1060240daV;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS116S0201000_24;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes18.dex */
public final class MultipleImagesPreviewModule extends BaseCmtInputModule<C1046250dDw, C1046240dDv> implements InterfaceC1060240daV, InterfaceC1038780d1t {

    /* renamed from: m, reason: collision with root package name */
    public ViewStubDelegate<View> f8990m;
    public C1036920cyt n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;

    @Override // X.InterfaceC1038780d1t
    public final boolean Lu0() {
        View view;
        C1036920cyt c1036920cyt = this.n;
        if (c1036920cyt == null || (view = c1036920cyt.LIZ) == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1060240daV
    public final View xi1() {
        ViewStubDelegate<View> viewStubDelegate = this.f8990m;
        if ((viewStubDelegate != null && viewStubDelegate.LIZJ) || (0 != 0 && viewStubDelegate != null)) {
            return viewStubDelegate.LIZJ();
        }
        return null;
    }

    @Override // X.InterfaceC1038780d1t
    public final void lV(int i) {
        C1036920cyt c1036920cyt = this.n;
        if (c1036920cyt != null) {
            c1036920cyt.LIZIZ(i, null);
        }
    }

    public final void LJJIJIIJI(ImageModel imageModel) {
        List<ImageModel> list;
        C1036920cyt c1036920cyt = this.n;
        if (c1036920cyt != null) {
            c1036920cyt.LIZ(imageModel);
        }
        C1055690dTA c1055690dTA = this.e;
        C1054440dR9.LJFF(c1055690dTA.d, UGCMonitor.TYPE_PHOTO, c1055690dTA.q, "");
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null && (list = inputContentLJI.LJFF) != null) {
            list.remove(imageModel);
        }
        C1036920cyt c1036920cyt2 = this.n;
        if (c1036920cyt2 != null) {
            C1421605ad c1421605ad = c1036920cyt2.LIZJ;
            if (c1421605ad == null || c1421605ad.getItemCount() == 0) {
                jp(true);
            }
        }
    }

    public final void LJJIJIIJIL(String str) {
        int size;
        List<ImageModel> list;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null && (list = inputContentLJI.LJFF) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        eventMapBuilderNewBuilder.appendParam("pic_num", size);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_signal", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule", "com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule", "mobMultiAdd", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(android.view.View r8) {
        /*
            r7 = this;
            java.lang.String r0 = "rootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            super.LJJII(r8)
            r0 = 2131412853(0x7f0ac775, float:1.844691E38)
            r5 = 0
            com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate r1 = X.C1037840d0N.LIZ(r0, r8, r5)
            r3 = 0
            if (r1 == 0) goto L7e
            r0 = 8
            r1.LJII(r0)
        L18:
            r7.f8990m = r1
            X.0cyt r4 = new X.0cyt
            X.0dTA r0 = r7.e
            androidx.fragment.app.FragmentActivity r6 = r0.b
            if (r1 == 0) goto L7c
            android.view.View r2 = r1.LIZJ()
        L26:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.CommentMultiImagePreviewAddBtnSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4b
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentEvaluatePageBuildExp.LIZ()
            if (r0 != 0) goto L4a
            X.0dTA r0 = r7.e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.d
            if (r0 == 0) goto L7a
            java.lang.String r1 = r0.LIZIZ
        L42:
            java.lang.String r0 = "1201"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4b
        L4a:
            r5 = 1
        L4b:
            X.0dTA r0 = r7.e
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = r0.g
            r4.<init>(r6, r2, r5, r0)
            r7.n = r4
            com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$2 r1 = new com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$2
            r1.<init>()
            r4.LIZLLL = r1
            X.05ad r0 = r4.LIZJ
            if (r0 == 0) goto L61
            r0.c = r1
        L61:
            VM extends com.ss.android.ugc.aweme.arch.logic.StateViewModel<S> r2 = r7.a
            com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$3 r1 = new kotlin.jvm.internal.PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$3
                static {
                    /*
                        com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$3 r0 = new com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$3
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$3) com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$3.INSTANCE com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$3
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$3.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<X.0dDw> r3 = X.C1046250dDw.class
                        java.lang.String r2 = "getPageEvent()Lcom/ss/android/ugc/aweme/arch/logic/DataWrapper;"
                        r1 = 0
                        java.lang.String r0 = "pageEvent"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$3.<init>():void");
                }

                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        X.0dDw r2 = (X.C1046250dDw) r2
                        X.0dfD<X.0dJZ> r0 = r2.LIZ
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$3.get(java.lang.Object):java.lang.Object");
                }
            }
            com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$4 r0 = new com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$4
            r0.<init>(r7, r3)
            r2.gl1(r1, r0)
            VM extends com.ss.android.ugc.aweme.arch.logic.StateViewModel<S> r2 = r7.a
            com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$5 r1 = new kotlin.jvm.internal.PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$5
                static {
                    /*
                        com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$5 r0 = new com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$5
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$5) com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$5.INSTANCE com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$5
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$5.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<X.0dDw> r3 = X.C1046250dDw.class
                        java.lang.String r2 = "getLifeCycleEvent()Lcom/ss/android/ugc/aweme/comment/list/event/LifeCycleEvent;"
                        r1 = 0
                        java.lang.String r0 = "lifeCycleEvent"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$5.<init>():void");
                }

                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        X.0dDw r2 = (X.C1046250dDw) r2
                        X.0dX0 r0 = r2.LIZIZ
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$5.get(java.lang.Object):java.lang.Object");
                }
            }
            com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$6 r0 = new com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$6
            r0.<init>(r7, r3)
            r2.gl1(r1, r0)
            return
        L7a:
            r1 = r3
            goto L42
        L7c:
            r2 = r3
            goto L26
        L7e:
            r1 = r3
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule.LJJII(android.view.View):void");
    }

    @Override // X.InterfaceC1038780d1t
    public final void jp(boolean z) {
        List<ImageModel> list;
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null && (list = inputContentLJI.LJFF) != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C1055690dTA c1055690dTA = this.e;
                C1054440dR9.LJFF(c1055690dTA.d, UGCMonitor.TYPE_PHOTO, c1055690dTA.q, "");
            }
        }
        InputContent inputContentLJI2 = this.e.LJI();
        if (inputContentLJI2 != null) {
            inputContentLJI2.LIZ();
        }
        C1036920cyt c1036920cyt = this.n;
        if (c1036920cyt != null) {
            C1421605ad c1421605ad = c1036920cyt.LIZJ;
            if (c1421605ad != null) {
                ((ArrayList) c1421605ad.d).clear();
            }
            View view = c1036920cyt.LIZ;
            if (view != null) {
                view.setVisibility(8);
            }
            RecyclerView recyclerView = c1036920cyt.LIZIZ;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
        }
        if (z) {
            C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
            C1055690dTA c1055690dTA2 = this.e;
            c1036380cy1.getClass();
            InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA2);
            if (interfaceC1036390cy2LIZ != null) {
                interfaceC1036390cy2LIZ.Ru0(true);
            }
            C1036960cyx c1036960cyx = InterfaceC1036970cyy.c0;
            C1055690dTA c1055690dTA3 = this.e;
            c1036960cyx.getClass();
            InterfaceC1036970cyy interfaceC1036970cyyLIZ = C1036960cyx.LIZ(c1055690dTA3);
            if (interfaceC1036970cyyLIZ != null) {
                interfaceC1036970cyyLIZ.Fm0();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0URJ event) {
        List<ImageModel> list;
        Object orNull;
        int i;
        InputContent inputContentLJI;
        List<ImageModel> list2;
        List<ImageModel> list3;
        List<ImageModel> list4;
        Intrinsics.checkNotNullParameter(event, "event");
        InputContent inputContentLJI2 = this.e.LJI();
        if (inputContentLJI2 != null && (list = inputContentLJI2.LJFF) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(list, event.LIZ)) != null && (i = event.LIZIZ) >= 0 && (inputContentLJI = this.e.LJI()) != null && (list2 = inputContentLJI.LJFF) != null && i < list2.size()) {
            InputContent inputContentLJI3 = this.e.LJI();
            if (inputContentLJI3 != null && (list4 = inputContentLJI3.LJFF) != null) {
                list4.remove(event.LIZ);
            }
            InputContent inputContentLJI4 = this.e.LJI();
            if (inputContentLJI4 != null && (list3 = inputContentLJI4.LJFF) != 0) {
                list3.add(event.LIZIZ, orNull);
            }
            C1036920cyt c1036920cyt = this.n;
            if (c1036920cyt != null) {
                c1036920cyt.LIZIZ(event.LIZ, Integer.valueOf(event.LIZIZ));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    @Override // X.InterfaceC1038780d1t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dk(java.util.List<com.ss.android.ugc.aweme.comment.model.ImageModel> r19) {
        /*
            r18 = this;
            java.lang.String r0 = "selectedImageModelList"
            r2 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r8 = r18
            X.0dTA r0 = r8.e
            com.ss.android.ugc.aweme.comment.input.InputContent r0 = r0.LJI()
            if (r0 == 0) goto L1b
            r1 = 0
            r7 = 125(0x7d, float:1.75E-43)
            r3 = r1
            r4 = r1
            r5 = r1
            r6 = r1
            com.ss.android.ugc.aweme.comment.input.InputContent.LJI(r0, r1, r2, r3, r4, r5, r6, r7)
        L1b:
            X.0cyt r0 = r8.n
            if (r0 == 0) goto L22
            r0.LJ(r2)
        L22:
            X.0cyx r1 = X.InterfaceC1036970cyy.c0
            X.0dTA r0 = r8.e
            r1.getClass()
            X.0cyy r0 = X.C1036960cyx.LIZ(r0)
            if (r0 == 0) goto L32
            r0.Fm0()
        L32:
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPreviewEdit.LIZ()
            r14 = 2
            if (r0 == 0) goto L87
            java.lang.String r9 = "comment_preview_edit_guide"
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.CommentPreviewEditSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0cxq r0 = (X.C1036270cxq) r0
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto L85
            int r10 = r0.intValue()
        L4d:
            r11 = 1000(0x3e8, double:4.94E-321)
            kotlin.Lazy r0 = r8.p
            java.lang.Object r13 = r0.getValue()
            com.bytedance.dux.popover.DuxPopover r13 = (com.bytedance.dux.popover.DuxPopover) r13
            boolean r0 = r8.LJJIJ(r9, r10, r11, r13)
            if (r0 == 0) goto L87
        L5d:
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForHunterOpenCommentPanel.LIZ()
            if (r0 == 0) goto L84
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L84
            X.0dTA r0 = r8.e
            androidx.fragment.app.Fragment r0 = r0.e
            if (r0 == 0) goto L84
            androidx.lifecycle.LifecycleCoroutineScope r3 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r0)
            if (r3 == 0) goto L84
            kotlinx.coroutines.CoroutineDispatcher r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            r5 = 0
            com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$asyncUpdateImageModel$1 r6 = new com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$asyncUpdateImageModel$1
            r6.<init>(r2, r8, r5)
            r7 = 2
            r8 = r5
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
        L84:
            return
        L85:
            r10 = 2
            goto L4d
        L87:
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPreviewEdit.LIZ()
            if (r0 != 0) goto La3
            java.lang.String r13 = "comment_preview_feed_guide"
            r15 = 200(0xc8, double:9.9E-322)
            kotlin.Lazy r0 = r8.o
            java.lang.Object r0 = r0.getValue()
            com.bytedance.dux.popover.DuxPopover r0 = (com.bytedance.dux.popover.DuxPopover) r0
            r12 = r8
            r17 = r0
            boolean r0 = r12.LJJIJ(r13, r14, r15, r17)
            if (r0 == 0) goto La3
            goto L5d
        La3:
            boolean r0 = X.C0QME.LIZ()
            if (r0 == 0) goto L5d
            X.0dTA r0 = r8.e
            com.ss.android.ugc.aweme.comment.input.InputContent r0 = r0.LJI()
            if (r0 == 0) goto L5d
            java.util.List<com.ss.android.ugc.aweme.comment.model.ImageModel> r0 = r0.LJFF
            if (r0 == 0) goto L5d
            int r1 = r0.size()
            r0 = 1
            if (r1 <= r0) goto L5d
            java.lang.String r13 = "comment_multi_image_guide"
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.CommentMultiImageDragGuideSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0cyr r0 = (X.C1036900cyr) r0
            java.lang.Integer r0 = r0.LIZ()
            if (r0 == 0) goto Ld0
            int r14 = r0.intValue()
        Ld0:
            r15 = 1000(0x3e8, double:4.94E-321)
            kotlin.Lazy r0 = r8.q
            java.lang.Object r0 = r0.getValue()
            com.bytedance.dux.popover.DuxPopover r0 = (com.bytedance.dux.popover.DuxPopover) r0
            r12 = r8
            r17 = r0
            r12.LJJIJ(r13, r14, r15, r17)
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule.dk(java.util.List):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2007707my event) {
        InputContent inputContentLJI;
        List<ImageModel> list;
        ImageModel imageModel;
        List<ImageModel> list2;
        List<ImageModel> list3;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i >= 0 && (inputContentLJI = this.e.LJI()) != null && (list = inputContentLJI.LJFF) != null && i < list.size()) {
            InputContent inputContentLJI2 = this.e.LJI();
            if (inputContentLJI2 != null && (list3 = inputContentLJI2.LJFF) != null) {
                imageModel = (ImageModel) CollectionsKt___CollectionsKt.getOrNull(list3, event.LIZ);
            } else {
                imageModel = null;
            }
            InputContent inputContentLJI3 = this.e.LJI();
            if (inputContentLJI3 != null && (list2 = inputContentLJI3.LJFF) != null) {
                list2.remove(event.LIZ);
            }
            C1036920cyt c1036920cyt = this.n;
            if (c1036920cyt != null) {
                c1036920cyt.LIZ(imageModel);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(X.C0KKA r5) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule.onEvent(X.0KKA):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C405020Fnd event) {
        List<ImageModel> list;
        ImageModel imageModel;
        Intrinsics.checkNotNullParameter(event, "event");
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null && (list = inputContentLJI.LJFF) != null && (imageModel = (ImageModel) CollectionsKt___CollectionsKt.getOrNull(list, event.LIZ)) != null) {
            if (event.LIZIZ) {
                imageModel.setLiveVideo(null);
                imageModel.setLiveProgress(null);
                imageModel.setLiveDuration(null);
            } else {
                imageModel.setLiveVideo(imageModel.getOriginLiveVideo());
                imageModel.setLiveProgress(imageModel.getOriginLiveProgress());
                imageModel.setLiveDuration(imageModel.getOriginLiveDuration());
            }
            lV(event.LIZ);
        }
    }

    @Override // X.InterfaceC1038780d1t
    public final void iW(int i, ImageModel newImage) {
        Intrinsics.checkNotNullParameter(newImage, "newImage");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS116S0201000_24(this, i, newImage, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipleImagesPreviewModule(C1055690dTA inputContext, C1046240dDv viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(inputContext, 289));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(inputContext, 322));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(inputContext, 323));
        EventBusWrapper.register(this);
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1060240daV.class, this, fragment);
            C1056400dUJ.LIZLLL(InterfaceC1038780d1t.class, this, fragment);
        }
    }

    public final boolean LJJIJ(final String repoName, int i, long j, final DuxPopover duxPopover) {
        final View viewLIZJ;
        C1061010dbk c1061010dbk = new C1061010dbk();
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        c1061010dbk.LIZ = repoName;
        c1061010dbk.LIZ(1, 1);
        c1061010dbk.LIZJ(i);
        C1061020dbl.LIZ(c1061010dbk.LIZIZ());
        if (C1061020dbl.LJII(repoName)) {
            ViewStubDelegate<View> viewStubDelegate = this.f8990m;
            if (viewStubDelegate != null && (viewLIZJ = viewStubDelegate.LIZJ()) != null) {
                ThreadUtils.LIZJ(j, new Runnable() { // from class: X.0cxf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DuxPopover duxPopover2 = duxPopover;
                        if (duxPopover2 != null) {
                            duxPopover2.show(viewLIZJ, 48, false);
                        }
                        C1061020dbl.LIZIZ(repoName);
                    }
                });
            }
            return true;
        }
        return false;
    }
}
