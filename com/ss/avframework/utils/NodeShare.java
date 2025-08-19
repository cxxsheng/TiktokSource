package com.ss.avframework.utils;

import com.ss.avframework.utils.NodeDataListener;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class NodeShare {
    public DataListener dataListener = new DataListener();
    public int iso = -1;
    public int cameraType = 0;

    public int getCameraType() {
        return this.cameraType;
    }

    public DataListener getDataListener() {
        return this.dataListener;
    }

    public int getIso() {
        return this.iso;
    }

    public void setCameraType(int i) {
        this.cameraType = i;
    }

    public void setIso(int i) {
        this.iso = i;
    }

    public class DataListener {
        public LinkedList<NodeDataListener.BitrateRaditoListener> bitrateListeners = new LinkedList<>();
        public final Object lock = new Object();

        public void registerBitrateChange(NodeDataListener.BitrateRaditoListener bitrateRaditoListener) {
            synchronized (this.lock) {
                this.bitrateListeners.add(bitrateRaditoListener);
            }
        }

        public DataListener() {
        }

        public <T> void updateBitrateRatio(T t2) {
            synchronized (this.lock) {
                Iterator<NodeDataListener.BitrateRaditoListener> it = this.bitrateListeners.iterator();
                while (it.hasNext()) {
                    it.next().onBitrateRatioChange(t2);
                }
            }
        }
    }
}
