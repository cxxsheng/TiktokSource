package com.ss.android.ugc.aweme.publish.settingsmanager.display;

import X.C0TDN;
import X.C0TE7;
import X.C1273204rn;
import X.C2256591DDy;
import X.C769230Tzi;
import X.InterfaceC2256521DDr;
import Y.ACListenerS40S0100000_2;
import Y.AComparatorS71S0000000_18;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.publish.settingsmanager.BaseSettingsManager;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.display.AdvanceSettingsPanel;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.FuncNoticeType;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes11.dex */
public final class AdvanceSettingsPanel extends BottomSheetDialogFragment implements InterfaceC2256521DDr {
    public static final Companion Companion = new Companion();
    public DismissAction dismissAction = DismissAction.DEFAULT;
    public Function1<? super DismissAction, Unit> onDismissListener;
    public BaseSettingsManager settingsManager;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes23.dex */
    public static final class DismissAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DismissAction[] $VALUES;
        public static final DismissAction DEFAULT;
        public static final DismissAction TOUCH_OUTSIDE;

        public static EnumEntries<DismissAction> getEntries() {
            return $ENTRIES;
        }

        public static DismissAction[] values() {
            return (DismissAction[]) $VALUES.clone();
        }

        static {
            DismissAction dismissAction = new DismissAction("TOUCH_OUTSIDE", 0);
            TOUCH_OUTSIDE = dismissAction;
            DismissAction dismissAction2 = new DismissAction("DEFAULT", 1);
            DEFAULT = dismissAction2;
            DismissAction[] dismissActionArr = {dismissAction, dismissAction2};
            $VALUES = dismissActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dismissActionArr);
        }

        public static DismissAction valueOf(String str) {
            return (DismissAction) Enum.valueOf(DismissAction.class, str);
        }

        public DismissAction(String str, int i) {
        }
    }

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        if (IPadCommonServiceDelegate.INSTANCE.LJIIZILJ()) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Function1<? super DismissAction, Unit> function1 = this.onDismissListener;
        if (function1 != null) {
            function1.invoke(this.dismissAction);
        }
    }

    public final void setOnDismissListener(Function1<? super DismissAction, Unit> function1) {
        this.onDismissListener = function1;
    }

    public final void bindSettingsManager(BaseSettingsManager settingsManager) {
        Intrinsics.checkNotNullParameter(settingsManager, "settingsManager");
        this.settingsManager = settingsManager;
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f12028e, true));
    }

    private final List<C0TDN> splitSettings(List<? extends BasePublishSettingItem<?>> list) {
        ArrayList arrayList = new ArrayList();
        Ref.IntRef intRef = new Ref.IntRef();
        for (SettingGroup settingGroup : SequencesKt___SequencesKt.sortedWith(ArraysKt___ArraysKt.asSequence(SettingGroup.values()), new AComparatorS71S0000000_18(0))) {
            arrayList.add(new C0TDN(settingGroup, SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.sortedWith(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(list), new ALambdaS902S0100000_18(settingGroup, 80)), new AComparatorS71S0000000_18(1)), new ALambdaS902S0100000_18(intRef, 81)))));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!((C0TDN) next).LIZIZ.isEmpty()) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        List<BasePublishSettingItem<?>> listEmptyList;
        ViewGroup.LayoutParams layoutParams;
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        BaseSettingsManager baseSettingsManager = this.settingsManager;
        if (baseSettingsManager == null || (listEmptyList = baseSettingsManager.LIZLLL(DisplayPosition.ADVANCE_SETTINGS_PANEL)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            dismissAllowingStateLoss();
            return;
        }
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3610));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mmi), new ACListenerS40S0100000_2(this, 3611));
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._8p_res_0x7f0a05c0);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Tx
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view2) != 0) {
                    outRect.top = C423810Gcq.LIZ(15.5d);
                }
            }
        });
        if (listEmptyList.size() > 7) {
            recyclerView.getLayoutParams().height = (int) UIUtils.dip2Px(recyclerView.getContext(), 422.0f);
            layoutParams = recyclerView.getLayoutParams();
        } else if (listEmptyList.size() <= 4) {
            recyclerView.setPadding(0, 0, 0, 0);
            recyclerView.getLayoutParams().height = (int) UIUtils.dip2Px(recyclerView.getContext(), 290.0f);
            layoutParams = recyclerView.getLayoutParams();
        } else {
            recyclerView.getLayoutParams().height = -2;
            layoutParams = recyclerView.getLayoutParams();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams);
        final Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final List<C0TDN> listSplitSettings = splitSettings(listEmptyList);
        Intrinsics.checkNotNull(recyclerView);
        final C769230Tzi c769230Tzi = new C769230Tzi(recyclerView);
        recyclerView.setAdapter(new RecyclerView.Adapter<C0TE7>(this, context, listSplitSettings, c769230Tzi) { // from class: X.0TE6
            public final Context a;
            public final List<C0TDN> b;
            public final C769230Tzi c;
            public final /* synthetic */ AdvanceSettingsPanel d;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C0TE7(this.d, this.a, this.c);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                List<C0TE5> list;
                C0TE7 holder = (C0TE7) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C0TDN dataHolder = this.b.get(i);
                holder.getClass();
                Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(holder.c);
                C0TDN c0tdn = holder.d;
                if (c0tdn != null && (list = c0tdn.LIZIZ) != null) {
                    AdvanceSettingsPanel advanceSettingsPanel = holder.e;
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        ((C0TE5) it.next()).LIZIZ.LIZLLL.LIZIZ.removeObservers(advanceSettingsPanel);
                    }
                }
                holder.d = dataHolder;
                List<C0TE5> list2 = dataHolder.LIZIZ;
                AdvanceSettingsPanel advanceSettingsPanel2 = holder.e;
                int i2 = 0;
                for (Object obj : list2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C0TE5 c0te5 = (C0TE5) obj;
                    c0te5.LIZIZ.LJIILL(holder.b, advanceSettingsPanel2, holder.c, DisplayPosition.ADVANCE_SETTINGS_PANEL, c0te5.LIZ);
                    if (i2 < dataHolder.LIZIZ.size() - 1) {
                        View view2 = new View(holder.a);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, C423810Gcq.LIZ(0.5d));
                        layoutParams2.leftMargin = C423810Gcq.LIZ(48.0d);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view2.getContext(), R.color.LineReverse2));
                        holder.c.addView(view2);
                        c0te5.LIZIZ.LIZLLL.LIZIZ.observe(advanceSettingsPanel2, new C1314704yU(new ALambdaS491S0200000_18(holder, view2, 21)));
                    }
                    i2 = i3;
                }
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(listSplitSettings, "settingGroups");
                Intrinsics.checkNotNullParameter(c769230Tzi, "rootContainerProxy");
                this.d = this;
                this.a = context;
                this.b = listSplitSettings;
                this.c = c769230Tzi;
            }
        });
        CreativeMonitorExperiment.LJII("publish_advanced_setteings_page_show", new ALambdaS902S0100000_18(this, 79));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2bfe, viewGroup, false);
    }

    public static final class Companion {
        public static void LIZ(AppCompatActivity activity, BaseSettingsManager settingsManager, FuncNoticeType funcNoticeType, Function1 function1) {
            AdvanceSettingsPanel advanceSettingsPanel;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(settingsManager, "settingsManager");
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("AdvanceSettingsPanel");
            if (!(fragmentFindFragmentByTag instanceof AdvanceSettingsPanel) || (advanceSettingsPanel = (AdvanceSettingsPanel) fragmentFindFragmentByTag) == null) {
                advanceSettingsPanel = new AdvanceSettingsPanel();
            }
            advanceSettingsPanel.bindSettingsManager(settingsManager);
            advanceSettingsPanel.setOnDismissListener(function1);
            try {
                if (!advanceSettingsPanel.isAdded()) {
                    advanceSettingsPanel.show(supportFragmentManager, "AdvanceSettingsPanel");
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pu.set6.dis22.adv14", "s", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            CreativeMonitorExperiment.LJII("click_advanced_settings", new ALambdaS241S0300000_18(settingsManager.LIZIZ.getPageType(), settingsManager.LIZ, funcNoticeType, 18));
        }
    }
}
