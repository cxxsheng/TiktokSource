package kotlin.jvm.internal;

import X.C1097480eYZ;
import X.C1098960eax;
import X.C757360TgZ;
import X.C757720Th9;
import X.InterfaceC741680SwN;
import X.InterfaceC757740ThB;
import android.app.Activity;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.cutsame.prepare.MediaPrepareHelper;
import com.bytedance.ies.cutsame.prepare.PrepareFailureMessage;
import com.bytedance.ies.cutsame.prepare.VEConfig;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic.SingleCutSameLogicParams;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic.SingleLogicPresenter;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ALambdaS10S0600000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0Th7] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0600000_18 aLambdaS10S0600000_18) {
        boolean z;
        InterfaceC757740ThB interfaceC757740ThB;
        SingleLogicPresenter singleLogicPresenter = (SingleLogicPresenter) aLambdaS10S0600000_18.l5;
        if (!singleLogicPresenter.h) {
            SingleCutSameLogicParams singleCutSameLogicParams = (SingleCutSameLogicParams) aLambdaS10S0600000_18.l2;
            if (singleCutSameLogicParams.e == null) {
                if (!singleLogicPresenter.LIZIZ((Activity) aLambdaS10S0600000_18.l0, singleCutSameLogicParams, (ArrayList) aLambdaS10S0600000_18.l3, (ArrayList) aLambdaS10S0600000_18.l4) && (interfaceC757740ThB = (InterfaceC757740ThB) aLambdaS10S0600000_18.l1) != null) {
                    interfaceC757740ThB.onError(-2001, "");
                }
            } else {
                ArrayList arrayList = (ArrayList) aLambdaS10S0600000_18.l3;
                if (arrayList != null && !arrayList.isEmpty()) {
                    VEConfig vEConfig = C1098960eax.LIZ;
                    VEConfig vEConfig2 = ((SingleCutSameLogicParams) aLambdaS10S0600000_18.l2).e;
                    Intrinsics.checkNotNull(vEConfig2);
                    Intrinsics.checkNotNullParameter(vEConfig2, "<set-?>");
                    C1098960eax.LIZ = vEConfig2;
                    final SingleLogicPresenter singleLogicPresenter2 = (SingleLogicPresenter) aLambdaS10S0600000_18.l5;
                    final Activity activity = (Activity) aLambdaS10S0600000_18.l0;
                    final ArrayList arrayList2 = (ArrayList) aLambdaS10S0600000_18.l3;
                    final SingleCutSameLogicParams singleCutSameLogicParams2 = (SingleCutSameLogicParams) aLambdaS10S0600000_18.l2;
                    final ArrayList arrayList3 = (ArrayList) aLambdaS10S0600000_18.l4;
                    final InterfaceC757740ThB interfaceC757740ThB2 = (InterfaceC757740ThB) aLambdaS10S0600000_18.l1;
                    final ?? r8 = new C757720Th9() { // from class: X.0Th7
                        @Override // X.C757720Th9, X.InterfaceC1098910eas
                        public final void LIZ(PrepareFailureMessage failure) {
                            Intrinsics.checkNotNullParameter(failure, "failure");
                            InterfaceC757740ThB interfaceC757740ThB3 = interfaceC757740ThB2;
                            if (interfaceC757740ThB3 != null) {
                                interfaceC757740ThB3.onError(-2002, failure.getFailMessage());
                            }
                        }

                        @Override // X.C757720Th9, X.InterfaceC1098910eas
                        public final void onProgress(int i) {
                            SingleLogicPresenter singleLogicPresenter3 = singleLogicPresenter2;
                            int i2 = singleLogicPresenter3.i + (singleLogicPresenter3.k * i) + singleLogicPresenter3.j;
                            singleLogicPresenter3.i = i2;
                            InterfaceC757740ThB interfaceC757740ThB3 = interfaceC757740ThB2;
                            if (interfaceC757740ThB3 != null) {
                                interfaceC757740ThB3.onProgress(i2);
                            }
                        }

                        @Override // X.C757720Th9, X.InterfaceC1098910eas
                        public final void onSucceed(List<C757760ThD> mediaList) {
                            InterfaceC757740ThB interfaceC757740ThB3;
                            Intrinsics.checkNotNullParameter(mediaList, "mediaList");
                            if (!singleLogicPresenter2.LIZIZ(activity, singleCutSameLogicParams2, arrayList2, arrayList3) && (interfaceC757740ThB3 = interfaceC757740ThB2) != null) {
                                interfaceC757740ThB3.onError(-2001, "");
                            }
                        }
                    };
                    singleLogicPresenter2.getClass();
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (true) {
                        Object obj = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        MediaItem mediaItem = (MediaItem) it.next();
                        Iterator it2 = arrayList2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            if (Intrinsics.areEqual(((MediaItem) next).a, mediaItem.a)) {
                                obj = next;
                                break;
                            }
                        }
                        MediaItem mediaItem2 = (MediaItem) obj;
                        if (mediaItem2 != null) {
                            z = mediaItem2.f;
                        } else {
                            z = false;
                        }
                        arrayList4.add(Boolean.valueOf(z));
                    }
                    C1097480eYZ.LIZ(activity);
                    Lazy lazy = MediaPrepareHelper.LIZ;
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(C757360TgZ.LIZ((MediaItem) it3.next()));
                    }
                    MediaPrepareHelper.LIZIZ(activity, arrayList4, null, arrayList5, new C757720Th9() { // from class: X.0Th8
                        @Override // X.C757720Th9, X.InterfaceC1098910eas
                        public final void onProgress(int i) {
                            C757720Th9 c757720Th9 = r8;
                            if (c757720Th9 != null) {
                                c757720Th9.onProgress(i);
                            }
                        }

                        @Override // X.C757720Th9, X.InterfaceC1098910eas
                        public final void LIZ(PrepareFailureMessage failure) {
                            Intrinsics.checkNotNullParameter(failure, "failure");
                            C757720Th9 c757720Th9 = r8;
                            if (c757720Th9 != null) {
                                c757720Th9.LIZ(failure);
                            }
                        }

                        @Override // X.C757720Th9, X.InterfaceC1098910eas
                        public final void onSucceed(List<C757760ThD> mediaList) {
                            Intrinsics.checkNotNullParameter(mediaList, "mediaList");
                            ArrayList<MediaItem> arrayList6 = arrayList2;
                            int i = 0;
                            for (Object obj2 : mediaList) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                C757760ThD c757760ThD = (C757760ThD) obj2;
                                if (c757760ThD.LIZLLL) {
                                    arrayList6.set(i, MediaItem.LIZ(arrayList6.get(i), 0L, null, c757760ThD.LIZ, 0L, null, arrayList6.get(i).p, null, 1013759));
                                }
                                i = i2;
                            }
                            C757720Th9 c757720Th9 = r8;
                            if (c757720Th9 != null) {
                                c757720Th9.onSucceed(mediaList);
                            }
                        }
                    });
                } else {
                    InterfaceC757740ThB interfaceC757740ThB3 = (InterfaceC757740ThB) aLambdaS10S0600000_18.l1;
                    if (interfaceC757740ThB3 != null) {
                        interfaceC757740ThB3.onError(-2001, "media item not valid");
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x02a8 A[PHI: r7
      0x02a8: PHI (r7v1 java.lang.Object) = (r7v2 java.lang.Object), (r7v2 java.lang.Object), (r7v5 java.lang.Object) binds: [B:58:0x02a6, B:50:0x028a, B:44:0x0274] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x038c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS10S0600000_18 r13) {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS10S0600000_18.invoke$0(kotlin.jvm.internal.ALambdaS10S0600000_18):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S0600000_18(SingleLogicPresenter singleLogicPresenter, SingleLogicPresenter singleLogicPresenter2, SingleCutSameLogicParams singleCutSameLogicParams, Activity activity, ArrayList<MediaItem> arrayList, ArrayList<TextItem> arrayList2, InterfaceC757740ThB interfaceC757740ThB) {
        super(0);
        this.$t = interfaceC757740ThB;
        this.l5 = singleLogicPresenter;
        this.l2 = singleLogicPresenter2;
        this.l0 = singleCutSameLogicParams;
        this.l3 = activity;
        this.l4 = arrayList;
        this.l1 = arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S0600000_18(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent2, GenericTemplate genericTemplate, InterfaceC741680SwN interfaceC741680SwN, PackEditorRuntime packEditorRuntime, NPApplyTarget nPApplyTarget, ArrayList<TrackChangeInfo> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l5 = infiniSlideSlipBottomStickerComponent;
        this.l0 = infiniSlideSlipBottomStickerComponent2;
        this.l1 = genericTemplate;
        this.l2 = interfaceC741680SwN;
        this.l3 = packEditorRuntime;
        this.l4 = nPApplyTarget;
    }
}
