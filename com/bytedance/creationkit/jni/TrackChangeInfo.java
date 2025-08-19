package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import java.util.ArrayList;

/* loaded from: classes32.dex */
public class TrackChangeInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public static ArrayList<TrackChangeInfo> createTrackChangeInfos() {
        return NLEPresetJNI.TrackChangeInfo_createTrackChangeInfos();
    }

    public ArrayList<SlotChangeInfo> getSlotChangeInfos() {
        return NLEPresetJNI.TrackChangeInfo_getSlotChangeInfos(this.swigCPtr, this);
    }

    public String getTrackID() {
        return NLEPresetJNI.TrackChangeInfo_trackID_get(this.swigCPtr, this);
    }

    public TrackChangeInfo() {
        this(NLEPresetJNI.new_TrackChangeInfo(), true);
    }

    public TrackChangeType getChangeType() {
        return TrackChangeType.swigToEnum(NLEPresetJNI.TrackChangeInfo_changeType_get(this.swigCPtr, this));
    }

    public NLETrackType getTrackType() {
        return NLETrackType.swigToEnum(NLEPresetJNI.TrackChangeInfo_trackType_get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_TrackChangeInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NLETrack getNewTrack() {
        long jTrackChangeInfo_newTrack_get = NLEPresetJNI.TrackChangeInfo_newTrack_get(this.swigCPtr, this);
        if (jTrackChangeInfo_newTrack_get == 0) {
            return null;
        }
        return new NLETrack(jTrackChangeInfo_newTrack_get, true);
    }

    public NLETrack getOriTrack() {
        long jTrackChangeInfo_oriTrack_get = NLEPresetJNI.TrackChangeInfo_oriTrack_get(this.swigCPtr, this);
        if (jTrackChangeInfo_oriTrack_get == 0) {
            return null;
        }
        return new NLETrack(jTrackChangeInfo_oriTrack_get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(TrackChangeInfo trackChangeInfo) {
        if (trackChangeInfo == null) {
            return 0L;
        }
        return trackChangeInfo.swigCPtr;
    }

    public void setSlotChangeInfos(ArrayList<SlotChangeInfo> arrayList) {
        NLEPresetJNI.TrackChangeInfo_setSlotChangeInfos(this.swigCPtr, this, arrayList);
    }

    public void setTrackID(String str) {
        NLEPresetJNI.TrackChangeInfo_trackID_set(this.swigCPtr, this, str);
    }

    public void setChangeType(TrackChangeType trackChangeType) {
        NLEPresetJNI.TrackChangeInfo_changeType_set(this.swigCPtr, this, trackChangeType.swigValue());
    }

    public void setNewTrack(NLETrack nLETrack) {
        NLEPresetJNI.TrackChangeInfo_newTrack_set(this.swigCPtr, this, NLETrack.LJJJJZI(nLETrack), nLETrack);
    }

    public void setOriTrack(NLETrack nLETrack) {
        NLEPresetJNI.TrackChangeInfo_oriTrack_set(this.swigCPtr, this, NLETrack.LJJJJZI(nLETrack), nLETrack);
    }

    public void setTrackType(NLETrackType nLETrackType) {
        NLEPresetJNI.TrackChangeInfo_trackType_set(this.swigCPtr, this, nLETrackType.swigValue());
    }

    public TrackChangeInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static TrackChangeInfo createAudioTrackChangeInfo(NLETrack nLETrack, NLETrack nLETrack2) {
        long jTrackChangeInfo_createAudioTrackChangeInfo = NLEPresetJNI.TrackChangeInfo_createAudioTrackChangeInfo(NLETrack.LJJJJZI(nLETrack), nLETrack, NLETrack.LJJJJZI(nLETrack2), nLETrack2);
        if (jTrackChangeInfo_createAudioTrackChangeInfo == 0) {
            return null;
        }
        return new TrackChangeInfo(jTrackChangeInfo_createAudioTrackChangeInfo, true);
    }

    public static TrackChangeInfo createEffectTrackChangeInfo(NLETrack nLETrack, NLETrack nLETrack2) {
        long jTrackChangeInfo_createEffectTrackChangeInfo = NLEPresetJNI.TrackChangeInfo_createEffectTrackChangeInfo(NLETrack.LJJJJZI(nLETrack), nLETrack, NLETrack.LJJJJZI(nLETrack2), nLETrack2);
        if (jTrackChangeInfo_createEffectTrackChangeInfo == 0) {
            return null;
        }
        return new TrackChangeInfo(jTrackChangeInfo_createEffectTrackChangeInfo, true);
    }

    public static TrackChangeInfo createTrackChangeInfoBetweenSameUUIDTracks(NLETrack nLETrack, NLETrack nLETrack2) {
        long jTrackChangeInfo_createTrackChangeInfoBetweenSameUUIDTracks = NLEPresetJNI.TrackChangeInfo_createTrackChangeInfoBetweenSameUUIDTracks(NLETrack.LJJJJZI(nLETrack), nLETrack, NLETrack.LJJJJZI(nLETrack2), nLETrack2);
        if (jTrackChangeInfo_createTrackChangeInfoBetweenSameUUIDTracks == 0) {
            return null;
        }
        return new TrackChangeInfo(jTrackChangeInfo_createTrackChangeInfoBetweenSameUUIDTracks, true);
    }
}
