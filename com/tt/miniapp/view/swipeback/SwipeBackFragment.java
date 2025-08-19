package com.tt.miniapp.view.swipeback;

import android.R;
import android.app.Activity;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.tt.miniapp.route.BaseRouteFragment;
import com.tt.miniapp.view.swipeback.SwipeBackLayout;

/* loaded from: classes46.dex */
public class SwipeBackFragment extends BaseRouteFragment {
    public boolean mLocking;
    public Animation mNoAnim;
    public SwipeBackLayout mSwipeBackLayout = new SwipeBackLayout(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());

    public SwipeBackLayout getSwipeBackLayout() {
        return this.mSwipeBackLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    public int getWindowBackground() {
        TypedArray typedArrayObtainStyledAttributes = getActivity().getTheme().obtainStyledAttributes(new int[]{R.attr.windowBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public SwipeBackFragment() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mSwipeBackLayout, new ViewGroup.LayoutParams(-1, -1));
        this.mSwipeBackLayout.setBackgroundColor(0);
        this.mSwipeBackLayout.setOnSwipeBackListener(new SwipeBackLayout.OnSwipeBackListener() { // from class: com.tt.miniapp.view.swipeback.SwipeBackFragment.1
            @Override // com.tt.miniapp.view.swipeback.SwipeBackLayout.OnSwipeBackListener
            public void onSwipeBack(Activity activity) {
                if (activity != null) {
                    activity.finish();
                }
            }
        });
    }

    public View attachToSwipeBack(View view) {
        this.mSwipeBackLayout.attachToFragment(this, view);
        return this.mSwipeBackLayout;
    }

    public void setEdgeLevel(int i) {
        this.mSwipeBackLayout.setEdgeLevel(i);
    }

    public void setSwipeBackEnable(boolean z) {
        this.mSwipeBackLayout.setEnableGesture(z);
    }

    private void setBackground(View view) {
        if (view != null && view.getBackground() == null) {
            view.setBackgroundResource(getWindowBackground());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        SwipeBackLayout swipeBackLayout;
        super.onHiddenChanged(z);
        if (z && (swipeBackLayout = this.mSwipeBackLayout) != null) {
            swipeBackLayout.hiddenFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("SWIPEBACKFRAGMENT_STATE_SAVE_IS_HIDDEN", isHidden());
    }

    public void setEdgeLevel(SwipeBackLayout.EdgeLevel edgeLevel) {
        this.mSwipeBackLayout.setEdgeLevel(edgeLevel);
    }

    private void initFragmentBackground(View view) {
        if (view instanceof SwipeBackLayout) {
            setBackground(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) view, 0));
        } else {
            setBackground(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View view = getView();
        initFragmentBackground(view);
        if (view != null) {
            view.setClickable(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            boolean z = bundle.getBoolean("SWIPEBACKFRAGMENT_STATE_SAVE_IS_HIDDEN");
            FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
            if (z) {
                fragmentTransactionBeginTransaction.hide(this);
            } else {
                fragmentTransactionBeginTransaction.show(this);
            }
            fragmentTransactionBeginTransaction.commit();
        }
        this.mNoAnim = AnimationUtils.loadAnimation(getActivity(), com.ss.android.ugc.aweme.R.anim.microapp_i_no_anim);
    }

    public View attachToSwipeBack(View view, SwipeBackLayout.EdgeLevel edgeLevel) {
        this.mSwipeBackLayout.attachToFragment(this, view);
        this.mSwipeBackLayout.setEdgeLevel(edgeLevel);
        return this.mSwipeBackLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i, boolean z, int i2) {
        if (this.mLocking) {
            return this.mNoAnim;
        }
        return super.onCreateAnimation(i, z, i2);
    }
}
