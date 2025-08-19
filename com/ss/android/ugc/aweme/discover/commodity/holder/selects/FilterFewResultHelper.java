package com.ss.android.ugc.aweme.discover.commodity.holder.selects;

import X.C10838045p;
import X.C1180830gj0;
import X.C1187770guC;
import X.C1214150hak;
import X.C938603ev;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectListStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS28S0310000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FilterFewResultHelper {
    public static final FilterFewResultHelper LIZ = new FilterFewResultHelper();

    public static void LIZ(Fragment fragment, LinearLayout linearLayout, int i, int i2, boolean z) {
        int width;
        int iLIZ;
        Fragment fragment2 = fragment;
        Intrinsics.checkNotNullParameter(fragment2, "fragment");
        Intrinsics.checkNotNullParameter(linearLayout, "linearLayout");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        linearLayout.setOrientation(1);
        ArrayList arrayList = new ArrayList();
        for (SelectItemStatus selectItemStatus : C1187770guC.LIZIZ(fragment2).l.LJIIIZ().getSubSelectItemList()) {
            if (Intrinsics.areEqual(selectItemStatus.getType(), "filter") && !TextUtils.isEmpty(selectItemStatus.getText())) {
                if (selectItemStatus instanceof SelectListStatus) {
                    if (C1180830gj0.LIZIZ(selectItemStatus.getComponentId())) {
                        arrayList.add(selectItemStatus);
                    }
                    List<SelectItemStatus> subSelectItemList = ((SelectListStatus) selectItemStatus).getSubSelectItemList();
                    if (subSelectItemList != null) {
                        for (SelectItemStatus selectItemStatus2 : subSelectItemList) {
                            String dataId = selectItemStatus2.getDataId();
                            if (dataId == null || !dataId.equals("all_ns_category")) {
                                arrayList.add(selectItemStatus2);
                            }
                        }
                    }
                } else {
                    arrayList.add(selectItemStatus);
                }
            }
        }
        int iLIZ2 = (int) C938603ev.LIZ(8);
        int iLIZ3 = (int) C938603ev.LIZ(14);
        int iLIZ4 = (int) C938603ev.LIZ(6);
        int iLIZ5 = (int) C938603ev.LIZ(2);
        int iLIZ6 = (int) C938603ev.LIZ(30);
        int iLIZ7 = (int) C938603ev.LIZ(105);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(13.0f);
        if (linearLayout.getWidth() == 0) {
            width = ScreenUtils.getScreenWidth(linearLayout.getContext());
        } else {
            width = linearLayout.getWidth();
        }
        ArrayList arrayList2 = new ArrayList();
        int i3 = width - (iLIZ6 * 2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(arrayList2);
        Iterator it = arrayList.iterator();
        int i4 = 0;
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            SelectItemStatus selectItemStatus3 = (SelectItemStatus) it.next();
            LIZ.getClass();
            String text = selectItemStatus3.getText();
            if (text != null) {
                str = text;
            }
            int iLIZ8 = (iLIZ2 * 2) + ((int) C938603ev.LIZ(Math.min((int) textPaint.measureText(str), iLIZ7))) + iLIZ3 + iLIZ4 + iLIZ5;
            int i5 = i4 + iLIZ8;
            if (i5 > i3) {
                arrayList2 = new ArrayList();
                arrayList2.add(selectItemStatus3);
                arrayList3.add(arrayList2);
                i4 = iLIZ8;
            } else if (i5 <= i3) {
                arrayList2.add(selectItemStatus3);
                i4 = i5;
            }
        }
        Iterator it2 = arrayList3.iterator();
        int i6 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ArrayList arrayList4 = (ArrayList) next;
            LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
            linearLayout.addView(linearLayout2);
            if (i6 != 0) {
                iLIZ = (int) C938603ev.LIZ(8);
            } else {
                iLIZ = 0;
            }
            linearLayout2.setPadding(iLIZ6, iLIZ, iLIZ6, 0);
            linearLayout2.setGravity(17);
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                SelectItemStatus selectItemStatus4 = (SelectItemStatus) it3.next();
                LIZ.getClass();
                String text2 = selectItemStatus4.getText();
                if (text2 == null) {
                    text2 = "";
                }
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                fragment2 = fragment2;
                ALambdaS28S0310000_26 aLambdaS28S0310000_26 = new ALambdaS28S0310000_26(fragment2, selectItemStatus4, z, linearLayout2, 0);
                int iLIZ9 = (int) C938603ev.LIZ(6);
                int iLIZ10 = (int) C938603ev.LIZ(5);
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, new ViewGroup.MarginLayoutParams(-2, -2));
                linearLayout3.setGravity(16);
                C1214150hak.LJII(linearLayout3, iLIZ4);
                linearLayout3.setPadding(iLIZ2, iLIZ10, iLIZ2, iLIZ10);
                linearLayout3.setBackgroundColor(i2);
                linearLayout3.setOutlineProvider(new C10838045p(iLIZ9));
                linearLayout3.setClipToOutline(true);
                DmtTextView dmtTextView = new DmtTextView(context);
                linearLayout3.addView(dmtTextView);
                ViewGroup.LayoutParams layoutParams = dmtTextView.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
                dmtTextView.setMaxWidth(iLIZ7);
                dmtTextView.setTextColor(i);
                dmtTextView.setText(text2);
                C1214150hak.LJII(dmtTextView, iLIZ5);
                dmtTextView.setTextSize(13.0f);
                dmtTextView.setSingleLine();
                dmtTextView.setMaxLines(1);
                dmtTextView.setLines(1);
                dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
                ImageView imageView = new ImageView(context);
                linearLayout3.addView(imageView);
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                layoutParams2.width = iLIZ3;
                layoutParams2.height = iLIZ3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                imageView.setImageResource(R.drawable.__res_0x7f081f3c);
                imageView.setColorFilter(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS16S0200000_2(aLambdaS28S0310000_26, linearLayout3, 421));
                linearLayout2.addView(linearLayout3);
            }
            i6 = i7;
        }
    }
}
