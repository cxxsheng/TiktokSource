package com.lynx.tasm.event;

import com.lynx.tasm.behavior.event.EventTargetBase;
import java.util.ArrayList;

/* loaded from: classes46.dex */
public class LynxEvent {
    public long mEventID;
    public String mName;
    public int mTag;
    public EventTargetBase mTarget;
    public long mTimestamp = System.currentTimeMillis();
    public LynxEventType mType;

    public enum LynxEventType {
        kNone,
        kTouch,
        kMouse,
        kWheel,
        kKeyboard,
        kCustom
    }

    public long getEventID() {
        return this.mEventID;
    }

    public String getName() {
        return this.mName;
    }

    public int getTag() {
        return this.mTag;
    }

    public EventTargetBase getTarget() {
        return this.mTarget;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public LynxEventType getType() {
        return this.mType;
    }

    public ArrayList<Object> getEventParams() {
        ArrayList<Object> arrayList = new ArrayList<>();
        arrayList.add(this.mName);
        arrayList.add(Integer.valueOf(this.mType.ordinal()));
        arrayList.add(Integer.valueOf(this.mTag));
        arrayList.add(Long.valueOf(this.mTimestamp));
        arrayList.add(Long.valueOf(this.mEventID));
        return arrayList;
    }

    public void setEventID(long j) {
        this.mEventID = j;
    }

    public void setTarget(EventTargetBase eventTargetBase) {
        this.mTarget = eventTargetBase;
    }

    public void setTimestamp(long j) {
        this.mTimestamp = j;
    }

    public LynxEvent(int i, String str, LynxEventType lynxEventType) {
        this.mTag = -1;
        this.mName = "";
        this.mTag = i;
        this.mName = str;
        this.mType = lynxEventType;
    }
}
