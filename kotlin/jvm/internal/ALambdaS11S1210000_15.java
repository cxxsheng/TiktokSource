package kotlin.jvm.internal;

import X.C0PSE;
import X.C271180AdF;
import X.C651380Pa1;
import X.C656470PiE;
import X.C659870Pni;
import X.C659880Pnj;
import X.C659920Pnn;
import X.C659930Pno;
import X.C659990Pnu;
import X.C660000Pnv;
import X.InterfaceC660150PoA;
import android.graphics.Bitmap;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.soloktv.activity.SoloKtvTemplateActivity;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.android.live.soloktv.view.MvControlTabWrapper;
import com.bytedance.android.live.soloktv.view.SoloKtvTemplatePreviewView;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.CloseChallengeType;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.KSongSettingDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.SwitchItemType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class ALambdaS11S1210000_15 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S1210000_15 aLambdaS11S1210000_15, Object obj) {
        C651380Pa1 c651380Pa1 = (C651380Pa1) obj;
        if (c651380Pa1.LIZ == CloseChallengeType.MULTI_CHORUS_CONFLICT_CHALLENGE) {
            if (c651380Pa1.LIZIZ) {
                ((KSongSettingDialog) aLambdaS11S1210000_15.l2).updateSettingByType.invoke((SwitchItemType) aLambdaS11S1210000_15.l1, Boolean.valueOf(aLambdaS11S1210000_15.z3), aLambdaS11S1210000_15.s0);
            } else {
                ((KSongSettingDialog) aLambdaS11S1210000_15.l2).reversalSwitchCheckedState((SwitchItemType) aLambdaS11S1210000_15.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S1210000_15 aLambdaS11S1210000_15, Object obj) {
        C656470PiE c656470PiEObtainSwitchItemView;
        if (!((Boolean) obj).booleanValue()) {
            ((KSongSettingDialog) aLambdaS11S1210000_15.l2).reversalSwitchCheckedState((SwitchItemType) aLambdaS11S1210000_15.l1);
        } else {
            C656470PiE c656470PiEObtainSwitchItemView2 = ((KSongSettingDialog) aLambdaS11S1210000_15.l2).obtainSwitchItemView((SwitchItemType) aLambdaS11S1210000_15.l1);
            if (c656470PiEObtainSwitchItemView2 != null) {
                c656470PiEObtainSwitchItemView2.LIZJ(aLambdaS11S1210000_15.z3, true);
            }
            if (((SwitchItemType) aLambdaS11S1210000_15.l1) == SwitchItemType.MULTI_CHORUS && aLambdaS11S1210000_15.z3 && !C0PSE.LIZ() && (c656470PiEObtainSwitchItemView = ((KSongSettingDialog) aLambdaS11S1210000_15.l2).obtainSwitchItemView(SwitchItemType.KTV_CHALLENGE)) != null) {
                c656470PiEObtainSwitchItemView.LIZJ(false, false);
            }
            C271180AdF.LIZIZ(aLambdaS11S1210000_15.s0, (SwitchItemType) aLambdaS11S1210000_15.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S1210000_15 aLambdaS11S1210000_15, Object obj) {
        RecyclerView.Adapter adapter;
        C659880Pnj c659880Pnj;
        C659920Pnn c659920Pnn;
        SoloKtvTemplateActivity soloKtvTemplateActivity;
        C659870Pni c659870Pni;
        View childAt;
        RecyclerView recyclerView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C659930Pno c659930Pno;
        SoloKtvTemplatePreviewView soloKtvTemplatePreviewView;
        Bitmap bm = (Bitmap) obj;
        InterfaceC660150PoA interfaceC660150PoA = null;
        if (!((SoloKtvTemplateActivity) aLambdaS11S1210000_15.l2).isFinishing() && (c659870Pni = (soloKtvTemplateActivity = (SoloKtvTemplateActivity) aLambdaS11S1210000_15.l2).k) != null) {
            ViewPager2 viewPager2 = soloKtvTemplateActivity.h;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galaryView");
                viewPager2 = null;
            }
            List list = (List) aLambdaS11S1210000_15.l1;
            boolean z = aLambdaS11S1210000_15.z3;
            if (viewPager2 != null) {
                childAt = viewPager2.getChildAt(0);
            } else {
                childAt = null;
            }
            if (childAt instanceof RecyclerView) {
                recyclerView = (RecyclerView) childAt;
            } else {
                recyclerView = null;
            }
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String strLIZ = ((C660000Pnv) it.next()).LIZ();
                    if (strLIZ != null) {
                        arrayList.add(strLIZ);
                    }
                }
            }
            c659870Pni.e = bm;
            int i = c659870Pni.d;
            if (i >= 0) {
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                } else {
                    viewHolderFindViewHolderForAdapterPosition = null;
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof C659930Pno) && (c659930Pno = (C659930Pno) viewHolderFindViewHolderForAdapterPosition) != null && (soloKtvTemplatePreviewView = c659930Pno.a) != null) {
                    SoloKtvTimelineManager soloKtvTimelineManager = soloKtvTemplatePreviewView.s;
                    if (soloKtvTimelineManager != null) {
                        soloKtvTimelineManager.LJIIJ(arrayList, true, z);
                    }
                    soloKtvTemplatePreviewView.f6201t = bm;
                    soloKtvTemplatePreviewView.LIZJ();
                }
                int i2 = c659870Pni.d - 8;
                if (i2 < 0) {
                    i2 = 0;
                }
                c659870Pni.notifyItemRangeChanged(i2, 8);
                c659870Pni.notifyItemRangeChanged(c659870Pni.d + 1, 8);
            }
        }
        if (Intrinsics.areEqual(aLambdaS11S1210000_15.s0, "upload")) {
            MvControlTabWrapper mvControlTabWrapper = (MvControlTabWrapper) ((SoloKtvTemplateActivity) aLambdaS11S1210000_15.l2).n.getValue();
            Intrinsics.checkNotNull(bm);
            mvControlTabWrapper.getClass();
            Intrinsics.checkNotNullParameter(bm, "bm");
            mvControlTabWrapper.LJIIL = bm;
            RecyclerView recyclerView2 = mvControlTabWrapper.LJIILL;
            if (recyclerView2 != null) {
                adapter = recyclerView2.getAdapter();
            } else {
                adapter = null;
            }
            if ((adapter instanceof C659880Pnj) && (c659880Pnj = (C659880Pnj) adapter) != null) {
                List<? extends InterfaceC660150PoA> list2 = c659880Pnj.b;
                if (list2 != null) {
                    interfaceC660150PoA = (InterfaceC660150PoA) KtvUtilsKt.LJJIJLIJ(0, list2);
                }
                if ((interfaceC660150PoA instanceof C659920Pnn) && (c659920Pnn = (C659920Pnn) interfaceC660150PoA) != null) {
                    c659920Pnn.LIZ = bm;
                    c659920Pnn.LIZIZ = true;
                    mvControlTabWrapper.LJJ = new Pair<>(0, c659920Pnn);
                }
                c659880Pnj.notifyItemChanged(0);
                List<? extends InterfaceC660150PoA> list3 = c659880Pnj.b;
                if (list3 != null) {
                    int i3 = 0;
                    for (Object obj2 : list3) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        InterfaceC660150PoA interfaceC660150PoA2 = (InterfaceC660150PoA) obj2;
                        if (interfaceC660150PoA2 instanceof C659990Pnu) {
                            C659990Pnu c659990Pnu = (C659990Pnu) interfaceC660150PoA2;
                            if (c659990Pnu.LIZIZ) {
                                c659990Pnu.LIZIZ = false;
                                c659880Pnj.notifyItemChanged(i3);
                            }
                        }
                        i3 = i4;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1210000_15(KSongSettingDialog kSongSettingDialog, SwitchItemType switchItemType, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = kSongSettingDialog;
        this.l1 = switchItemType;
        this.z3 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS11S1210000_15(SoloKtvTemplateActivity soloKtvTemplateActivity, SoloKtvTemplateActivity soloKtvTemplateActivity2, List<C660000Pnv> list, boolean z, String str) {
        super(1);
        this.$t = str;
        this.l2 = soloKtvTemplateActivity;
        this.l1 = soloKtvTemplateActivity2;
        this.z3 = list;
        this.s0 = z;
    }
}
