package com.ss.android.ugc.aweme.feed.detail_page_panel.dislike;

import X.C1031950cqs;
import X.C679420Qe9;
import X.C840490WrM;
import X.C859770XhM;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dislike.api.DislikeApiImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RecommendPageDislikePanel extends DuxBasicPanel {
    public static final C859770XhM Companion = new Object() { // from class: X.0XhM
    };
    public C1031950cqs param;
    public String quitMethod = "close_blank";
    public List<Integer> selectList;

    public final String getQuitMethod() {
        return this.quitMethod;
    }

    public final List<Integer> getSelectList() {
        return this.selectList;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanel, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        BottomSheetDialog bottomSheetDialog;
        BottomSheetBehavior<FrameLayout> behavior;
        super.onStart();
        if (getDialog() instanceof DuxBasePanelDialog) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.bytedance.dux.panel.DuxBasePanelDialog");
            ((DuxBasePanelDialog) dialog).removeMinHeight();
            Dialog dialog2 = getDialog();
            if ((dialog2 instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog2) != null && (behavior = bottomSheetDialog.getBehavior()) != null) {
                behavior.f7510m = false;
            }
        }
    }

    public final void setSelectList(List<Integer> list) {
        this.selectList = list;
    }

    public final void setQuitMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.quitMethod = str;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        BasicPanelDefaultHeader basicPanelDefaultHeader;
        super.onCreate(bundle);
        this.quitMethod = "close_blank";
        Context context = getContext();
        if (context != null) {
            basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
            basicPanelDefaultHeader.setForceSupportSwipeToClose(true);
            basicPanelDefaultHeader.switchToBlackIconStyle();
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 2069));
        } else {
            basicPanelDefaultHeader = null;
        }
        setPanelHeader(basicPanelDefaultHeader);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        FragmentActivity activity;
        View view;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C1031950cqs c1031950cqs = this.param;
        if (c1031950cqs != null) {
            String str = C679420Qe9.LIZJ;
            if (str == null) {
                str = "";
            }
            c1031950cqs.LIZ(c1031950cqs, str, C679420Qe9.LIZIZ());
        }
        C679420Qe9.LIZ();
        Context context = getContext();
        Object systemService = null;
        if (context != null) {
            systemService = context.getSystemService("input_method");
        }
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        Dialog dialog2 = getDialog();
        if ((dialog2 == null || (view = dialog2.getCurrentFocus()) == null) && ((activity = getActivity()) == null || (view = activity.getCurrentFocus()) == null)) {
            view = new View(getContext());
        }
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        super.onDismiss(dialog);
    }

    private final List<String> getDimensionList(List<Integer> list, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        C1031950cqs c1031950cqs = this.param;
        if (c1031950cqs == null) {
            return null;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (!linkedHashMap2.containsKey(Integer.valueOf(c1031950cqs.LJII.get(iIntValue).getDimension_id()))) {
                    linkedHashMap2.put(Integer.valueOf(c1031950cqs.LJII.get(iIntValue).getDimension_id()), CollectionsKt__CollectionsKt.mutableListOf(c1031950cqs.LJII.get(iIntValue).getServer_extra()));
                } else {
                    List list2 = (List) linkedHashMap2.get(Integer.valueOf(c1031950cqs.LJII.get(iIntValue).getDimension_id()));
                    if (list2 != null) {
                        list2.add(c1031950cqs.LJII.get(iIntValue).getServer_extra());
                    }
                    linkedHashMap2.get(Integer.valueOf(c1031950cqs.LJII.get(iIntValue).getDimension_id()));
                    if (list2 != null) {
                        linkedHashMap2.put(Integer.valueOf(c1031950cqs.LJII.get(iIntValue).getDimension_id()), list2);
                    }
                }
                arrayList.add(Unit.INSTANCE);
            }
        }
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"origin_voice\":\"");
            sb.append(str);
            sb.append("\"}");
            linkedHashMap2.put(14, CollectionsKt__CollectionsKt.mutableListOf(StringBuilderCache.release(sb)));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            int iIntValue2 = ((Number) entry.getKey()).intValue();
            Object value = entry.getValue();
            linkedHashMap.put("dimension_id", String.valueOf(iIntValue2));
            linkedHashMap.put("server_extras", value);
            String json = Json.INSTANCE.toJson(linkedHashMap);
            if (json != null) {
                arrayList2.add(json);
            }
        }
        return arrayList2;
    }

    public final void closePanelWhenCommit(boolean z, List<Integer> list, String str, String str2) {
        String str3;
        int i;
        C1031950cqs c1031950cqs = this.param;
        if (c1031950cqs == null) {
            return;
        }
        Aweme aweme = c1031950cqs.LIZIZ;
        String str4 = c1031950cqs.LIZLLL;
        String str5 = c1031950cqs.LJ;
        List<String> dimensionList = getDimensionList(list, str);
        if (Intrinsics.areEqual(c1031950cqs.LJ, "click_share_button")) {
            str3 = "dislike_button";
        } else {
            str3 = "long_press";
        }
        if (Intrinsics.areEqual(c1031950cqs.LJ, "click_share_button")) {
            i = 5;
        } else {
            i = 2;
        }
        DislikeApiImpl.LIZ(aweme, str4, str5, dimensionList, str3, i, c1031950cqs.LIZIZ());
        DuxToast.showToast(getContext(), C840490WrM.LIZIZ(), (Drawable) null);
        super.dismiss();
    }
}
