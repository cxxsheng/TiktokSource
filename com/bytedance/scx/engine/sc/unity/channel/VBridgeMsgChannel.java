package com.bytedance.scx.engine.sc.unity.channel;

import X.C12IO;
import com.bytedance.scx.utils.SCXMonitor;
import com.unity3d.player.UnityPlayer;

/* loaded from: classes35.dex */
public class VBridgeMsgChannel {
    public static C12IO msgCallback;

    public static void setMsgCallback(C12IO c12io) {
        msgCallback = c12io;
    }

    public static void sendMsgToUnity(String str) {
        UnityPlayer.UnitySendMessage("VBridge", "HandleMsgFrommNative", str);
    }

    public static void handleMsgFromUnity(String str) {
        C12IO c12io = msgCallback;
        if (c12io != null) {
            if (str != null) {
                c12io.onReceiveMsgFromUnity(str);
            } else {
                SCXMonitor.LIZ("handleMsgFromUnity", "mgs is null.");
            }
        }
    }
}
