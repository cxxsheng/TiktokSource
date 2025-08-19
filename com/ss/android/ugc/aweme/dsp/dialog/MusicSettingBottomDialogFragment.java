package com.ss.android.ugc.aweme.dsp.dialog;

import X.C0FQK;
import X.C0FQL;
import X.C0XNL;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MusicSettingBottomDialogFragment extends BottomSheetDialogFragment implements View.OnClickListener, SceneInterface {
    public static final C0FQK Companion = new Object() { // from class: X.0FQK
    };
    public Integer mCurrentId;
    public View mCurrentView;
    public List<DialogItem> mDialogItemArray;
    public C0FQL mOnItemClickListener;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.dsp.dialog.MusicSettingBottomDialogFragment.initItemView()");
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/dialog/MusicSettingBottomDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MusicSettingBottomDialogFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f1204bf;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_dsp_dialog_MusicSettingBottomDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final Integer getMCurrentId() {
        return this.mCurrentId;
    }

    public final View getMCurrentView() {
        return this.mCurrentView;
    }

    public final List<DialogItem> getMDialogItemArray() {
        return this.mDialogItemArray;
    }

    public final void setMCurrentId(Integer num) {
        this.mCurrentId = num;
    }

    public final void setMCurrentView(View view) {
        this.mCurrentView = view;
    }

    public final void setMDialogItemArray(List<DialogItem> list) {
        this.mDialogItemArray = list;
    }

    public final void setOnItemClickListener(C0FQL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mOnItemClickListener = listener;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ArrayList arrayList;
        Parcelable[] parcelableArray;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Integer numValueOf = null;
        if (arguments != null && (parcelableArray = arguments.getParcelableArray("KEY_DIALOG_ITEM_ARRAY")) != null) {
            arrayList = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.dialog.DialogItem");
                arrayList.add(parcelable);
            }
        } else {
            arrayList = null;
        }
        this.mDialogItemArray = arrayList;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            numValueOf = Integer.valueOf(arguments2.getInt("KEY_CUR_ID"));
        }
        this.mCurrentId = numValueOf;
    }

    public void com_ss_android_ugc_aweme_dsp_dialog_MusicSettingBottomDialogFragment__onClick$___twin___(View view) {
        Object next;
        int iIntValue;
        ImageView imageView;
        if (view != null) {
            int id = view.getId();
            if (id == R.id.tv_cancel) {
                dismiss();
                return;
            }
            List<DialogItem> list = this.mDialogItemArray;
            if (list == null) {
                return;
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (id == ((DialogItem) next).a) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            DialogItem dialogItem = (DialogItem) next;
            if (dialogItem == null) {
                return;
            }
            View view2 = this.mCurrentView;
            if (view2 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.mqe)) != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mqe);
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            this.mCurrentId = Integer.valueOf(id);
            this.mCurrentView = view;
            Integer num = dialogItem.b;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = dialogItem.a;
            }
            C0FQL c0fql = this.mOnItemClickListener;
            if (c0fql == null) {
                return;
            }
            c0fql.onItemClick(iIntValue);
        }
    }

    public static void com_ss_android_ugc_aweme_dsp_dialog_MusicSettingBottomDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(MusicSettingBottomDialogFragment musicSettingBottomDialogFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_dsp_dialog_MusicSettingBottomDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(musicSettingBottomDialogFragment, view);
        } else {
            OperateMonitor.onClick(view, musicSettingBottomDialogFragment.getClass().getName());
            com_ss_android_ugc_aweme_dsp_dialog_MusicSettingBottomDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(musicSettingBottomDialogFragment, view);
        }
    }

    public static void com_ss_android_ugc_aweme_dsp_dialog_MusicSettingBottomDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(MusicSettingBottomDialogFragment musicSettingBottomDialogFragment, View view) {
        String simpleName;
        musicSettingBottomDialogFragment.com_ss_android_ugc_aweme_dsp_dialog_MusicSettingBottomDialogFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(musicSettingBottomDialogFragment.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.di.MusicSettingBottomDialogFragment", "com_ss_android_ugc_aweme_dsp_dialog_MusicSettingBottomDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String string;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b93, viewGroup, false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("KEY_TITLE");
        } else {
            string = null;
        }
        textView.setText(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_cancel), this);
        initItemView(inflater, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lpe), bundle);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void initItemView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        List<DialogItem> list = this.mDialogItemArray;
        if (list != null) {
            for (DialogItem dialogItem : list) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d0b94, viewGroup, false);
                android_view_View_fork_by_sceneContext_setId(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, dialogItem.a);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xkx)).setText(dialogItem.c);
                if (!TextUtils.isEmpty(dialogItem.d)) {
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_desc);
                    textView.setVisibility(0);
                    textView.setText(dialogItem.d);
                }
                Integer num = this.mCurrentId;
                int i = dialogItem.a;
                if (num != null && num.intValue() == i) {
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mqe)).setVisibility(0);
                    this.mCurrentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }
                if (viewGroup != null) {
                    viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                View view = new View(getContext());
                if (viewGroup != null) {
                    viewGroup.addView(view);
                }
                view.getLayoutParams().width = -1;
                view.getLayoutParams().height = (int) UIUtils.dip2Px(view.getContext(), 0.5f);
                view.setBackgroundColor(ResourcesCompat.getColor(view.getResources(), R.color.LineReverse2, view.getContext().getTheme()));
            }
        }
    }
}
