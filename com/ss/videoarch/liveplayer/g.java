package com.ss.videoarch.liveplayer;

import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class g implements InvocationHandler {
    public final WeakReference<VideoLiveManager> a;

    public g(VideoLiveManager videoLiveManager) {
        this.a = new WeakReference<>(videoLiveManager);
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws JSONException, NumberFormatException {
        VideoLiveManager videoLiveManager = this.a.get();
        if (videoLiveManager == null) {
            return null;
        }
        if (method.getName().equals("updateFrameTerminatedDTS") && objArr.length >= 3) {
            videoLiveManager.updateFrameTerminatedDTS(((Integer) objArr[0]).intValue(), ((Long) objArr[1]).longValue(), ((Long) objArr[2]).longValue());
        } else {
            if (method.getName().equals("frameDTSNotify") && objArr.length >= 3) {
                videoLiveManager.frameDTSNotify(((Integer) objArr[0]).intValue(), ((Long) objArr[1]).longValue(), ((Long) objArr[2]).longValue());
                return null;
            }
            if (method.getName().equals("receiveBinarySei") && objArr.length >= 1) {
                videoLiveManager.receiveBinarySei((ByteBuffer) objArr[0]);
                return null;
            }
            if (method.getName().equals("onAbrDecisionInfo") && objArr.length >= 2) {
                videoLiveManager.onAbrDecisionInfo(((Long) objArr[0]).longValue(), (String) objArr[1]);
                return null;
            }
            if (method.getName().equals("getStrategyParams") && objArr.length >= 1) {
                return videoLiveManager.getStrategyParams((String) objArr[0]);
            }
            if (method.getName().equals("didReceivePacket") && objArr.length >= 3) {
                videoLiveManager.didReceivePacket(((Integer) objArr[0]).intValue(), ((Long) objArr[1]).longValue(), ((Long) objArr[2]).longValue(), (Map) objArr[3]);
                return null;
            }
            if (method.getName().equals("willRenderFrame") && objArr.length >= 4) {
                videoLiveManager.willRenderFrame(((Integer) objArr[0]).intValue(), ((Long) objArr[1]).longValue(), ((Long) objArr[2]).longValue(), (String) objArr[3]);
                return null;
            }
            if (method.getName().equals("onFrameAboutToBeRendered") && objArr.length >= 3) {
                videoLiveManager.onFrameAboutToBeRendered(((Integer) objArr[0]).intValue(), ((Long) objArr[1]).longValue(), ((Long) objArr[2]).longValue(), (Map) objArr[3]);
                return null;
            }
        }
        return null;
    }
}
