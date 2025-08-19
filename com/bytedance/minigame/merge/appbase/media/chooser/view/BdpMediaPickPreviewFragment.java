package com.bytedance.minigame.merge.appbase.media.chooser.view;

import X.C0XNL;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.media.BdpMediaEntity;
import com.bytedance.minigame.merge.appbase.media.chooser.BdpMediaPickActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes52.dex */
public class BdpMediaPickPreviewFragment extends Fragment implements View.OnClickListener, ViewPager.OnPageChangeListener, SceneInterface {
    public TextView bar_title;
    public ImageView btnBack;
    public Button btnDone;
    public ImageView check_image;
    public LinearLayout check_layout;
    public ArrayList<BdpMediaEntity> finalSelectList;
    public BdpMediaPickActivity pickActivity;
    public ArrayList<BdpMediaEntity> preSelectList;
    public ViewPager viewpager;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/minigame/merge/appbase/media/chooser/view/BdpMediaPickPreviewFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BdpMediaPickPreviewFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPickPreviewFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    public class FragmentAdapter extends FragmentStatePagerAdapter {
        public List<Fragment> mFragments;

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.mFragments.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int i) {
            return this.mFragments.get(i);
        }

        public FragmentAdapter(FragmentManager fragmentManager, List<Fragment> list) {
            super(fragmentManager);
            this.mFragments = list;
        }
    }

    private void setupView() throws Resources.NotFoundException {
        this.check_image.setSelected(true);
        int size = this.preSelectList.size();
        Button button = this.btnDone;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getString(R.string.__res_0x7f115c8e));
        sb.append("(");
        sb.append(size);
        sb.append("/");
        sb.append(size);
        sb.append(")");
        button.setText(StringBuilderCache.release(sb));
        TextView textView = this.bar_title;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("1/");
        sb2.append(this.preSelectList.size());
        textView.setText(StringBuilderCache.release(sb2));
        ArrayList arrayList = new ArrayList();
        Iterator<BdpMediaEntity> it = this.preSelectList.iterator();
        while (it.hasNext()) {
            arrayList.add(BdpMediaPreviewItemFragment.newInstance(it.next(), ""));
        }
        this.viewpager.setAdapter(new FragmentAdapter(getChildFragmentManager(), arrayList));
        this.viewpager.addOnPageChangeListener(this);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        TextView textView = this.bar_title;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i + 1);
        sb.append("/");
        sb.append(this.preSelectList.size());
        textView.setText(StringBuilderCache.release(sb));
        this.check_image.setSelected(this.finalSelectList.contains(this.preSelectList.get(i)));
    }

    public void com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPickPreviewFragment__onClick$___twin___(View view) {
        if (view == this.btnBack) {
            this.pickActivity.onPreviewDone(false, this.finalSelectList);
            this.pickActivity.getSupportFragmentManager().popBackStackImmediate();
            return;
        }
        if (view == this.btnDone) {
            this.pickActivity.onPreviewDone(true, this.finalSelectList);
            return;
        }
        if (view != this.check_layout) {
            return;
        }
        BdpMediaEntity bdpMediaEntity = this.preSelectList.get(this.viewpager.getCurrentItem());
        boolean zContains = this.finalSelectList.contains(bdpMediaEntity);
        this.check_image.setSelected(!zContains);
        if (!zContains) {
            this.finalSelectList.add(bdpMediaEntity);
        } else {
            this.finalSelectList.remove(bdpMediaEntity);
        }
        updateDoneView(this.finalSelectList.size(), this.preSelectList.size());
    }

    public static void com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPickPreviewFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BdpMediaPickPreviewFragment bdpMediaPickPreviewFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPickPreviewFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMediaPickPreviewFragment, view);
        } else {
            OperateMonitor.onClick(view, bdpMediaPickPreviewFragment.getClass().getName());
            com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPickPreviewFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMediaPickPreviewFragment, view);
        }
    }

    private void updateDoneView(int i, int i2) {
        Button button = this.btnDone;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getString(R.string.__res_0x7f115c8e));
        sb.append("(");
        sb.append(i);
        sb.append("/");
        sb.append(i2);
        sb.append(")");
        button.setText(StringBuilderCache.release(sb));
    }

    public static void com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPickPreviewFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BdpMediaPickPreviewFragment bdpMediaPickPreviewFragment, View view) {
        String simpleName;
        bdpMediaPickPreviewFragment.com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPickPreviewFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(bdpMediaPickPreviewFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.v.BdpMediaPickPreviewFragment", "com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPickPreviewFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2562, viewGroup, false);
        this.btnBack = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aw5);
        this.check_layout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aw8);
        this.check_image = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aw7);
        this.bar_title = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aw4);
        this.btnDone = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aw_);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.btnBack, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.check_layout, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.btnDone, this);
        this.viewpager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qx__res_0x7f0a7025);
        if (getActivity() != null && (getActivity() instanceof BdpMediaPickActivity)) {
            BdpMediaPickActivity bdpMediaPickActivity = (BdpMediaPickActivity) getActivity();
            this.pickActivity = bdpMediaPickActivity;
            this.preSelectList = bdpMediaPickActivity.getSelectedMedias();
            ArrayList<BdpMediaEntity> arrayList = new ArrayList<>();
            this.finalSelectList = arrayList;
            arrayList.addAll(this.preSelectList);
            setupView();
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
