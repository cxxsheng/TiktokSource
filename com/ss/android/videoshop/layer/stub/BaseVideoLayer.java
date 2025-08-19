package com.ss.android.videoshop.layer.stub;

import android.content.Context;
import android.os.Message;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.videoshop.api.LayerStateInquirer;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.command.IVideoLayerCommand;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.event.IVideoLayerEvent;
import com.ss.android.videoshop.layer.ILayer;
import com.ss.android.videoshop.layer.ILayerHost;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes40.dex */
public abstract class BaseVideoLayer implements ILayer, Comparable<BaseVideoLayer>, WeakHandler.IHandler {
    public boolean activated;
    public WeakHandler handler;
    public Map<ViewGroup, List<View>> lastAddedViews = new HashMap();
    public ILayerHost mLayerHost;
    public LayerStateInquirer mLayerStateInquirer;

    @Override // com.ss.android.videoshop.layer.ILayer
    public LayerStateInquirer createLayerStateInquirer() {
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public Set<Integer> getActivateEvents() {
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public boolean handleVideoEvent(IVideoLayerEvent iVideoLayerEvent) {
        return false;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public boolean isShowing() {
        return false;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public void onActivate(List<Integer> list, VideoStateInquirer videoStateInquirer) {
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public List<Pair<View, RelativeLayout.LayoutParams>> onCreateView(Context context, LayoutInflater layoutInflater) {
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public Map<View, RelativeLayout.LayoutParams> onCreateView(Context context) {
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public ILayerHost getHost() {
        return this.mLayerHost;
    }

    public WeakHandler getInternalHandler() {
        return this.handler;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public LayerStateInquirer getLayerStateInquirer() {
        return this.mLayerStateInquirer;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public boolean isActivated() {
        return this.activated;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public int getLayerType() {
        return getZIndex();
    }

    public PlayEntity getBindPlayEntity() {
        ILayerHost host = getHost();
        if (host != null) {
            return host.getBindPlayEntity();
        }
        return null;
    }

    public Object getData() {
        ILayerHost host = getHost();
        if (host != null) {
            return host.getData();
        }
        return null;
    }

    public ViewGroup getLayerMainContainer() {
        ILayerHost host = getHost();
        if (host != null) {
            return host.getLayerMainContainer();
        }
        return null;
    }

    public ViewGroup getLayerRootContainer() {
        ILayerHost host = getHost();
        if (host != null) {
            return host.getLayerRootContainer();
        }
        return null;
    }

    public Lifecycle getObservedLifecycle() {
        ILayerHost host = getHost();
        if (host != null) {
            return host.getObservedLifecycle();
        }
        return null;
    }

    public PlayEntity getPlayEntity() {
        ILayerHost host = getHost();
        if (host != null) {
            return host.getPlayEntity();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public VideoStateInquirer getVideoStateInquirer() {
        ILayerHost iLayerHost = this.mLayerHost;
        if (iLayerHost != null) {
            return iLayerHost.getVideoStateInquirer();
        }
        return null;
    }

    public BaseVideoLayer() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "BaseVideoLayer_<init>_handler");
        this.handler = weakHandler;
    }

    public Context getContext() {
        if (getHost() != null) {
            return getHost().getContext();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public boolean hasUI() {
        List<View> list = this.lastAddedViews.get(getLayerMainContainer());
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public void removeAllView() {
        for (Map.Entry<ViewGroup, List<View>> entry : this.lastAddedViews.entrySet()) {
            if (entry.getValue() != null) {
                Iterator<View> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    UIUtils.detachFromParent(it.next());
                }
            }
        }
        this.lastAddedViews.clear();
    }

    public void addViews() {
        Context context = getContext();
        List<Pair<View, RelativeLayout.LayoutParams>> listOnCreateView = onCreateView(context, getInflater(context));
        if (listOnCreateView != null && !listOnCreateView.isEmpty()) {
            for (Pair<View, RelativeLayout.LayoutParams> pair : listOnCreateView) {
                if (pair != null) {
                    addView2Host((View) pair.first, getLayerMainContainer(), (ViewGroup.LayoutParams) pair.second);
                }
            }
            return;
        }
        Map<View, RelativeLayout.LayoutParams> mapOnCreateView = onCreateView(getContext());
        if (mapOnCreateView != null && !mapOnCreateView.isEmpty()) {
            for (Map.Entry entry : new HashMap(mapOnCreateView).entrySet()) {
                addView2Host((View) entry.getKey(), getLayerMainContainer(), (ViewGroup.LayoutParams) entry.getValue());
            }
        }
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public void setActivated(boolean z) {
        this.activated = z;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public void setHost(ILayerHost iLayerHost) {
        this.mLayerHost = iLayerHost;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public void execCommand(IVideoLayerCommand iVideoLayerCommand) {
        ILayerHost iLayerHost = this.mLayerHost;
        if (iLayerHost != null) {
            iLayerHost.execCommand(iVideoLayerCommand);
        }
    }

    public LayoutInflater getInflater(Context context) {
        if (context == null) {
            return null;
        }
        return LayoutInflater.from(context);
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public <T extends LayerStateInquirer> T getLayerStateInquirer(Class<T> cls) {
        ILayerHost iLayerHost = this.mLayerHost;
        if (iLayerHost != null) {
            return (T) iLayerHost.getLayerStateInquirer(cls);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public boolean notifyEvent(IVideoLayerEvent iVideoLayerEvent) {
        ILayerHost iLayerHost = this.mLayerHost;
        if (iLayerHost != null && iLayerHost.notifyEvent(iVideoLayerEvent)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public void onRegister(ILayerHost iLayerHost) {
        setHost(iLayerHost);
        addViews();
        this.mLayerStateInquirer = createLayerStateInquirer();
    }

    @Override // java.lang.Comparable
    public int compareTo(BaseVideoLayer baseVideoLayer) {
        if (baseVideoLayer == null || getZIndex() > baseVideoLayer.getZIndex()) {
            return 1;
        }
        if (getZIndex() < baseVideoLayer.getZIndex()) {
            return -1;
        }
        return 0;
    }

    public <T> T getData(Class<T> cls) {
        ILayerHost host = getHost();
        if (host != null) {
            return (T) host.getData(cls);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public View getFirstAddedViewForGroup(ViewGroup viewGroup) {
        List<View> list = this.lastAddedViews.get(viewGroup);
        if (list != null && !list.isEmpty()) {
            return list.get(list.size() - 1);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public View getLastAddedViewForGroup(ViewGroup viewGroup) {
        List<View> list = this.lastAddedViews.get(viewGroup);
        if (list != null && !list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public boolean isLayerShowing(int... iArr) {
        if (iArr != null && this.mLayerHost != null) {
            for (int i : iArr) {
                ILayer layer = this.mLayerHost.getLayer(i);
                if (layer != null && layer.isShowing()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        int i = message.what;
        if (i == 100) {
            QmiHandler.removeMessages2(this.handler, 100);
            ILayerHost iLayerHost = this.mLayerHost;
            if (iLayerHost != null && iLayerHost.isDispatchingEvent()) {
                this.handler.sendEmptyMessageDelayed(100, 300L);
                return;
            } else {
                removeAllView();
                return;
            }
        }
        if (i != 101) {
            return;
        }
        ILayerHost iLayerHost2 = this.mLayerHost;
        if (iLayerHost2 != null && iLayerHost2.isDispatchingEvent()) {
            this.handler.sendMessageDelayed(message, 300L);
            return;
        }
        Object obj = message.obj;
        if (!(obj instanceof View)) {
            return;
        }
        UIUtils.detachFromParent((View) obj);
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public boolean isLayerShowing(List<Integer> list) {
        if (list != null && this.mLayerHost != null) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                ILayer layer = this.mLayerHost.getLayer(it.next().intValue());
                if (layer != null && layer.isShowing()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public void onUnregister(ILayerHost iLayerHost) {
        if (iLayerHost != null && iLayerHost.isDispatchingEvent()) {
            for (Map.Entry<ViewGroup, List<View>> entry : this.lastAddedViews.entrySet()) {
                if (entry.getValue() != null) {
                    Iterator<View> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        UIUtils.setViewVisibility(it.next(), 8);
                    }
                }
            }
            this.handler.sendEmptyMessageDelayed(100, 300L);
            return;
        }
        removeAllView();
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public void removeViewFromHost(View view) {
        ViewParent parent;
        List<View> list;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (list = this.lastAddedViews.get(parent)) != null) {
            list.remove(view);
            if (list.isEmpty()) {
                this.lastAddedViews.remove(parent);
            }
        }
        ILayerHost iLayerHost = this.mLayerHost;
        if (iLayerHost != null && iLayerHost.isDispatchingEvent()) {
            UIUtils.setViewVisibility(view, 8);
            this.handler.sendMessageDelayed(Message.obtain(this.handler, 101, view), 300L);
        } else {
            UIUtils.detachFromParent(view);
        }
    }

    public int findPositionForChild(View view, ViewGroup viewGroup) {
        if (view != null && viewGroup != null) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                if (view == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i)) {
                    return i;
                }
            }
        }
        return -2;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public void addView2Host(View view, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams) {
        List<View> linkedList;
        if (view != null && viewGroup != null && view.getParent() == null && getHost() != null) {
            int iFindPositionForChild = findPositionForChild(getLastAddedViewForGroup(viewGroup), viewGroup) + 1;
            if (iFindPositionForChild >= 0 || (iFindPositionForChild = getHost().findPositionForLayer(this, viewGroup)) >= 0) {
                if (layoutParams != null) {
                    viewGroup.addView(view, iFindPositionForChild, layoutParams);
                } else {
                    viewGroup.addView(view, iFindPositionForChild);
                }
                if (this.lastAddedViews.containsKey(viewGroup)) {
                    linkedList = this.lastAddedViews.get(viewGroup);
                    if (linkedList == null) {
                        return;
                    }
                } else {
                    linkedList = new LinkedList<>();
                }
                linkedList.add(0, view);
                this.lastAddedViews.put(viewGroup, linkedList);
            }
        }
    }
}
