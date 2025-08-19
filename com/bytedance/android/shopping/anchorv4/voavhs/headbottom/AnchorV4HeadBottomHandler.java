package com.bytedance.android.shopping.anchorv4.voavhs.headbottom;

import X.C1054803xf;
import X.C332180CtR;
import X.C335350CyY;
import X.C337140D3l;
import X.C337150D3m;
import X.C357840Dtj;
import X.InterfaceC328280Cn9;
import X.InterfaceC328350CnG;
import X.InterfaceC330420Cqb;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes53.dex */
public final class AnchorV4HeadBottomHandler implements InterfaceC328350CnG {
    public final RecyclerView LIZ;
    public final InterfaceC328280Cn9 LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;

    @Override // X.InterfaceC328350CnG
    public final void k3(boolean z) {
    }

    @Override // X.InterfaceC328350CnG
    public final void i3() {
        C332180CtR c332180CtR;
        List<ECUrlModel> listLJIIIIZZ;
        InterfaceC330420Cqb interfaceC330420Cqb;
        AnchorV4HeadV2VO anchorV4HeadV2VORS;
        Integer bottomHeight;
        C332180CtR c332180CtR2;
        boolean z;
        if (!this.LJFF) {
            RecyclerView recyclerView = this.LIZ;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
            RecyclerView recyclerView2 = this.LIZ;
            Context context = recyclerView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView.setAdapter(new C332180CtR(recyclerView2, context, this.LIZIZ));
            recyclerView.setAdapter(recyclerView.getAdapter());
            recyclerView.setVisibility(0);
            InterfaceC328280Cn9 interfaceC328280Cn9 = this.LIZIZ;
            if ((interfaceC328280Cn9 instanceof InterfaceC330420Cqb) && (interfaceC330420Cqb = (InterfaceC330420Cqb) interfaceC328280Cn9) != null && (anchorV4HeadV2VORS = interfaceC330420Cqb.rS()) != null && (bottomHeight = anchorV4HeadV2VORS.getBottomHeight()) != null && bottomHeight.intValue() > 0) {
                int iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(bottomHeight.intValue()));
                RecyclerView recyclerView3 = this.LIZ;
                ViewGroup.LayoutParams layoutParams = recyclerView3.getLayoutParams();
                layoutParams.height = iLIZIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView3, layoutParams);
                RecyclerView.Adapter adapter = this.LIZ.getAdapter();
                if ((adapter instanceof C332180CtR) && (c332180CtR2 = (C332180CtR) adapter) != null) {
                    c332180CtR2.k = iLIZIZ;
                    if (C335350CyY.LIZ() && anchorV4HeadV2VORS.getEnableBottomFillBlur()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c332180CtR2.l = z;
                }
            }
            this.LJFF = true;
        }
        RecyclerView.Adapter adapter2 = this.LIZ.getAdapter();
        if ((adapter2 instanceof C332180CtR) && (c332180CtR = (C332180CtR) adapter2) != null) {
            InterfaceC328280Cn9 interfaceC328280Cn92 = this.LIZIZ;
            if (interfaceC328280Cn92 != null && (listLJIIIIZZ = interfaceC328280Cn92.LJIIIIZZ()) != null && c332180CtR.getItemCount() == listLJIIIIZZ.size()) {
                return;
            }
            c332180CtR.d = null;
            c332180CtR.notifyDataSetChanged();
        }
    }

    @Override // X.InterfaceC328350CnG
    public final void l3(final int i) {
        InterfaceC330420Cqb interfaceC330420Cqb;
        Function2<ViewGroup, Integer, Unit> function2 = new Function2<ViewGroup, Integer, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.headbottom.AnchorV4HeadBottomHandler$onHeadSpecialWidthChange$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(ViewGroup viewGroup, Integer num) {
                ViewGroup viewGroup2 = viewGroup;
                num.intValue();
                Intrinsics.checkNotNullParameter(viewGroup2, "viewGroup");
                if (i != viewGroup2.getLayoutParams().width) {
                    int i2 = i;
                    ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
                    layoutParams.width = i2;
                    layoutParams.height = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
                }
                return Unit.INSTANCE;
            }
        };
        int childCount = this.LIZ.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.LIZ.getChildAt(i2);
            if (childAt instanceof ViewGroup) {
                RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
                Integer numValueOf = null;
                if (layoutManager != null) {
                    numValueOf = Integer.valueOf(layoutManager.getPosition(childAt));
                }
                InterfaceC328280Cn9 interfaceC328280Cn9 = this.LIZIZ;
                if ((interfaceC328280Cn9 instanceof InterfaceC330420Cqb) && (interfaceC330420Cqb = (InterfaceC330420Cqb) interfaceC328280Cn9) != null && numValueOf != null && numValueOf.intValue() < interfaceC330420Cqb.me()) {
                    function2.invoke(childAt, Integer.valueOf(i2));
                }
            }
        }
    }

    public AnchorV4HeadBottomHandler(C1054803xf recyclerView, InterfaceC328280Cn9 interfaceC328280Cn9) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = recyclerView;
        this.LIZIZ = interfaceC328280Cn9;
        this.LIZJ = ScreenUtils.getScreenWidth2(recyclerView.getContext());
    }

    @Override // X.InterfaceC328350CnG
    public final void j3(int i, Bitmap bitmap) {
        C332180CtR c332180CtR;
        RecyclerView.Adapter adapter = this.LIZ.getAdapter();
        if ((adapter instanceof C332180CtR) && (c332180CtR = (C332180CtR) adapter) != null && bitmap != null) {
            C337150D3m c337150D3m = C337140D3l.LIZ;
            if (PdpMessageOpt.LIZIZ.LJ() && c332180CtR.LLLLL(i) && c332180CtR.j.get(i) == null && !c332180CtR.LLLLLILLIL(i, bitmap.getWidth(), bitmap.getHeight())) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, bitmap.getHeight() - c332180CtR.k, bitmap.getWidth(), c332180CtR.k, c332180CtR.f, true);
                c332180CtR.j.put(i, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                c332180CtR.LLLLIL(i, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            }
        }
    }

    @Override // X.InterfaceC328350CnG
    public final void h3(int i, Bitmap bitmap) {
        C332180CtR c332180CtR;
        InterfaceC330420Cqb interfaceC330420Cqb;
        AnchorV4HeadV2VO anchorV4HeadV2VORS;
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        RecyclerView.Adapter adapter = this.LIZ.getAdapter();
        ECUrlModel eCUrlModel = null;
        if ((adapter instanceof C332180CtR) && (c332180CtR = (C332180CtR) adapter) != null && c332180CtR.l) {
            List<? extends ECUrlModel> list = c332180CtR.d;
            if (list != null) {
                eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list, i);
            }
            if (c332180CtR.LLLLLIL(eCUrlModel, i) && c332180CtR.i.get(i) == null) {
                try {
                    InterfaceC328280Cn9 interfaceC328280Cn9 = c332180CtR.c;
                    if ((interfaceC328280Cn9 instanceof InterfaceC330420Cqb) && (interfaceC330420Cqb = (InterfaceC330420Cqb) interfaceC328280Cn9) != null && (anchorV4HeadV2VORS = interfaceC330420Cqb.rS()) != null && (cells = anchorV4HeadV2VORS.getCells()) != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, i)) != null) {
                        float screenWidth = UIUtils.getScreenWidth(c332180CtR.b);
                        Float wHScale = headerContentModel.getWHScale(false);
                        if (wHScale != null) {
                            fFloatValue = wHScale.floatValue();
                        } else {
                            fFloatValue = 1.0f;
                        }
                        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((int) ((bitmap.getHeight() / (screenWidth / fFloatValue)) * c332180CtR.k), bitmap.getHeight());
                        c332180CtR.i.put(i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, bitmap.getHeight() - iCoerceAtMost, bitmap.getWidth(), iCoerceAtMost, c332180CtR.f, true));
                        c332180CtR.LLLLIL(i, c332180CtR.i.get(i));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.hea3.hea4", "ovicovblufin1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    @Override // X.InterfaceC328350CnG
    public final void m3(boolean z, boolean z2, Integer num, Integer num2) {
        int iIntValue;
        int i;
        int iIntValue2;
        LinearLayoutManager linearLayoutManager;
        int iIntValue3;
        int iIntValue4 = 0;
        if (z2) {
            RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                if (num != null) {
                    iIntValue3 = num.intValue();
                } else {
                    iIntValue3 = 0;
                }
                if (num2 != null) {
                    iIntValue4 = num2.intValue();
                }
                linearLayoutManager.scrollToPositionWithOffset(iIntValue3, iIntValue4);
                return;
            }
            return;
        }
        RecyclerView recyclerView = this.LIZ;
        if (z) {
            if (num != null) {
                iIntValue2 = (num.intValue() - this.LIZLLL) * this.LIZJ;
            } else {
                iIntValue2 = 0;
            }
        } else if (num != null) {
            if (num2 != null) {
                iIntValue = (num.intValue() * this.LIZJ) + num2.intValue();
                i = (this.LIZLLL * this.LIZJ) + this.LJ;
                iIntValue2 = iIntValue - i;
            }
            iIntValue2 = 0;
        } else {
            if (num2 != null) {
                iIntValue = num2.intValue();
                i = this.LJ;
                iIntValue2 = iIntValue - i;
            }
            iIntValue2 = 0;
        }
        recyclerView.scrollBy(iIntValue2, 0);
        if (num != null) {
            this.LIZLLL = num.intValue();
        }
        if (num2 == null || z) {
            return;
        }
        this.LJ = num2.intValue();
    }
}
