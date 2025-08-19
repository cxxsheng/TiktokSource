package com.tt.miniapp.secrecy.ui;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.secrecy.MiniAppSecrecyService;
import com.tt.miniapp.secrecy.SecrecyChangedListener;
import com.tt.miniapp.secrecy.SecrecyEntity;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public class SecrecyUIHelper extends ContextService<BdpAppContext> implements SecrecyChangedListener {
    public MenuBtnHelper mBtnHelper;
    public MenuItemHelper mItemHelper;
    public SecrecyTipViewHelper mSecrecyTipViewHelper;
    public SecrecyEntity mShownEntity;
    public List<SecrecyEntity> mStartedEntityList;

    @Override // com.tt.miniapp.secrecy.SecrecyChangedListener
    public boolean callOnMainThread() {
        return true;
    }

    public BdpTitleBar getCurrentPageTitleBar() {
        return null;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public SecrecyEntity getShownEntity() {
        return this.mShownEntity;
    }

    public void switch2NextSecrecy() {
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.secrecy.ui.SecrecyUIHelper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SecrecyUIHelper.this.updateShownEntity(SecrecyUIHelper.this.getNextEntity(), 2);
            }
        });
    }

    public boolean needAnim2Hide() {
        if (this.mStartedEntityList.size() != 1) {
            return true;
        }
        return !Objects.equals(this.mShownEntity, this.mStartedEntityList.get(0));
    }

    public SecrecyEntity getNextEntity() {
        int iIndexOf;
        int size = this.mStartedEntityList.size() - 1;
        if (size < 0) {
            return null;
        }
        SecrecyEntity secrecyEntity = this.mShownEntity;
        if (secrecyEntity != null && (iIndexOf = this.mStartedEntityList.indexOf(secrecyEntity)) >= 0) {
            return this.mStartedEntityList.get((iIndexOf + 1) % (size + 1));
        }
        return this.mStartedEntityList.get(size);
    }

    public View createShareTestSecrecyTipView(Context context) {
        return this.mSecrecyTipViewHelper.createTipView(context);
    }

    public void registerView(ImageView imageView) {
        this.mBtnHelper.registerView(imageView);
    }

    public void unRegisterView(ImageView imageView) {
        this.mBtnHelper.unRegisterView(imageView);
    }

    public SecrecyUIHelper(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mStartedEntityList = new LinkedList();
        this.mBtnHelper = new MenuBtnHelper(this);
        this.mItemHelper = new MenuItemHelper(this);
        this.mSecrecyTipViewHelper = new SecrecyTipViewHelper(this);
        ((MiniAppSecrecyService) bdpAppContext.getService(MiniAppSecrecyService.class)).registerListener(-1, this);
    }

    @Override // com.tt.miniapp.secrecy.SecrecyChangedListener
    public void onStop(int i) {
        boolean zRemove = this.mStartedEntityList.remove(new SecrecyEntity(i));
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStop, res=");
            sb.append(zRemove);
            BdpLogger.d("SecrecyUIHelper", StringBuilderCache.release(sb));
        }
    }

    @Override // com.tt.miniapp.secrecy.SecrecyChangedListener
    public void onStart(int i) {
        SecrecyEntity secrecyEntity = new SecrecyEntity(i);
        if (!this.mStartedEntityList.contains(secrecyEntity)) {
            this.mStartedEntityList.add(secrecyEntity);
        }
        if (Objects.equals(this.mShownEntity, secrecyEntity)) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("SecrecyUIHelper", "onStart, failed, showing");
                return;
            }
            return;
        }
        updateShownEntity(secrecyEntity, 1);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStart, type=");
            sb.append(i);
            BdpLogger.d("SecrecyUIHelper", StringBuilderCache.release(sb));
        }
    }

    public View createNewSecrecyTipView(Context context, boolean z) {
        return this.mItemHelper.createNewSecrecyTipView(context, z);
    }

    public void updateShownEntity(SecrecyEntity secrecyEntity, int i) {
        this.mShownEntity = secrecyEntity;
        this.mBtnHelper.updateState(i);
    }
}
