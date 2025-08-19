package com.bytedance.android.xr.fusion;

import X.C1815020xDt;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.InterfaceC1814580xDB;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.XrParticipantFeature;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FusionFeatureManager {
    public static final /* synthetic */ int LIZJ = 0;
    public final Function0<XrRoomInfo> LIZ;
    public final HashMap<FusionFeature, MutableLiveData<Long>> LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FusionFeature {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FusionFeature[] $VALUES;
        public static final FusionFeature CAMERA_OFF;
        public static final FusionFeature CAMERA_SWITCH;
        public static final FusionFeature EFFECT_PLAY;
        public static final FusionFeature FEED_SHARE_SUPPORT_APPLY;
        public static final FusionFeature FEED_SHARE_SUPPORT_LIVE;
        public static final FusionFeature FEED_SHARE_SUPPORT_SPEED;
        public static final FusionFeature GROUP_CALLEE_PRE_JOIN;
        public static final FusionFeature INVITE;
        public static final FusionFeature MAKE_UP;
        public static final FusionFeature MODIFY_MIC_STATUS;
        public static final FusionFeature PRE_JOIN_ROOM;
        public static final FusionFeature RTV_FEED;
        public static final FusionFeature RTV_GAME;
        public static final FusionFeature SHOW_AVATAR;
        public static final FusionFeature STICKER_PANEL;
        public static final FusionFeature SUPPORT_RTM;
        public final int value;

        public static EnumEntries<FusionFeature> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static FusionFeature[] values() {
            return (FusionFeature[]) $VALUES.clone();
        }

        static {
            FusionFeature fusionFeature = new FusionFeature("CAMERA_OFF", 0, 0);
            CAMERA_OFF = fusionFeature;
            FusionFeature fusionFeature2 = new FusionFeature("CAMERA_SWITCH", 1, 1);
            CAMERA_SWITCH = fusionFeature2;
            FusionFeature fusionFeature3 = new FusionFeature("STICKER_PANEL", 2, 2);
            STICKER_PANEL = fusionFeature3;
            FusionFeature fusionFeature4 = new FusionFeature("MAKE_UP", 3, 3);
            MAKE_UP = fusionFeature4;
            FusionFeature fusionFeature5 = new FusionFeature("EFFECT_PLAY", 4, 4);
            EFFECT_PLAY = fusionFeature5;
            FusionFeature fusionFeature6 = new FusionFeature("PRE_JOIN_ROOM", 5, 5);
            PRE_JOIN_ROOM = fusionFeature6;
            FusionFeature fusionFeature7 = new FusionFeature("INVITE", 6, 6);
            INVITE = fusionFeature7;
            FusionFeature fusionFeature8 = new FusionFeature("RTV_FEED", 7, 7);
            RTV_FEED = fusionFeature8;
            FusionFeature fusionFeature9 = new FusionFeature("RTV_GAME", 8, 8);
            RTV_GAME = fusionFeature9;
            FusionFeature fusionFeature10 = new FusionFeature("GROUP_CALLEE_PRE_JOIN", 9, 9);
            GROUP_CALLEE_PRE_JOIN = fusionFeature10;
            FusionFeature fusionFeature11 = new FusionFeature("SUPPORT_RTM", 10, 10);
            SUPPORT_RTM = fusionFeature11;
            FusionFeature fusionFeature12 = new FusionFeature("SHOW_AVATAR", 11, 11);
            SHOW_AVATAR = fusionFeature12;
            FusionFeature fusionFeature13 = new FusionFeature("FEED_SHARE_SUPPORT_LIVE", 12, 12);
            FEED_SHARE_SUPPORT_LIVE = fusionFeature13;
            FusionFeature fusionFeature14 = new FusionFeature("FEED_SHARE_SUPPORT_APPLY", 13, 13);
            FEED_SHARE_SUPPORT_APPLY = fusionFeature14;
            FusionFeature fusionFeature15 = new FusionFeature("FEED_SHARE_SUPPORT_SPEED", 14, 14);
            FEED_SHARE_SUPPORT_SPEED = fusionFeature15;
            FusionFeature fusionFeature16 = new FusionFeature("MODIFY_MIC_STATUS", 15, 15);
            MODIFY_MIC_STATUS = fusionFeature16;
            FusionFeature[] fusionFeatureArr = {fusionFeature, fusionFeature2, fusionFeature3, fusionFeature4, fusionFeature5, fusionFeature6, fusionFeature7, fusionFeature8, fusionFeature9, fusionFeature10, fusionFeature11, fusionFeature12, fusionFeature13, fusionFeature14, fusionFeature15, fusionFeature16};
            $VALUES = fusionFeatureArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fusionFeatureArr);
        }

        public static FusionFeature valueOf(String str) {
            return (FusionFeature) Enum.valueOf(FusionFeature.class, str);
        }

        public FusionFeature(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FusionFeatureManager(Function0<? extends XrRoomInfo> getRoomInfo) {
        Intrinsics.checkNotNullParameter(getRoomInfo, "getRoomInfo");
        this.LIZ = getRoomInfo;
        this.LIZIZ = new HashMap<>();
    }

    public final boolean LJFF(FusionFeature feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if ((LIZJ(LIZLLL(false), feature) & FeatureFunctionMask.HIDE.getValue()) == 0) {
            return false;
        }
        return true;
    }

    public final void LIZ(boolean z) {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FusionFeatureManager", "checkFeatureUpdate.", 1);
        List<InterfaceC1814580xDB> listLIZLLL = LIZLLL(false);
        Set<FusionFeature> setKeySet = this.LIZIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (FusionFeature fusionFeature : setKeySet) {
            MutableLiveData<Long> mutableLiveData = this.LIZIZ.get(fusionFeature);
            if (mutableLiveData != null && (!z || (fusionFeature != FusionFeature.CAMERA_OFF && fusionFeature != FusionFeature.CAMERA_SWITCH))) {
                Intrinsics.checkNotNull(fusionFeature);
                long jLIZJ = LIZJ(listLIZLLL, fusionFeature);
                Long value = mutableLiveData.getValue();
                if (value == null || jLIZJ != value.longValue() || fusionFeature == FusionFeature.EFFECT_PLAY || fusionFeature == FusionFeature.INVITE) {
                    C1822360xPj.LJ(mutableLiveData, Long.valueOf(jLIZJ));
                }
            }
        }
    }

    public final List<InterfaceC1814580xDB> LIZLLL(boolean z) {
        List<ServerRoomParticipant> listLJIILL;
        if (z) {
            XrRoomInfo xrRoomInfoInvoke = this.LIZ.invoke();
            if (xrRoomInfoInvoke == null || (listLJIILL = xrRoomInfoInvoke.LJIILL()) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIILL) {
                ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) obj;
                if (serverRoomParticipant.isAccepted() || serverRoomParticipant.isOnTheCall()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        XrRoomInfo xrRoomInfoInvoke2 = this.LIZ.invoke();
        if (xrRoomInfoInvoke2 == null) {
            return null;
        }
        return xrRoomInfoInvoke2.LJIILL();
    }

    public final boolean LJ(FusionFeature feature, boolean z) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if ((LIZJ(LIZLLL(z), feature) & FeatureFunctionMask.FORBID.getValue()) != 0) {
            return true;
        }
        return false;
    }

    public static long LIZJ(List list, FusionFeature feature) throws NumberFormatException {
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(feature, "feature");
        long j = Long.parseLong("0");
        int[] iArr = C1815020xDt.LIZ;
        switch (iArr[feature.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                Long lValueOf = Long.valueOf(Long.parseLong(LIZIZ(feature, list, null)));
                long jLongValue3 = 0;
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue() & FeatureFunctionMask.HIDE.getValue();
                } else {
                    jLongValue = 0;
                }
                long j2 = j + jLongValue;
                switch (iArr[feature.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                        if (list != null) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Long lValueOf2 = Long.valueOf(Long.parseLong(LIZIZ(feature, list, Long.valueOf(((InterfaceC1814580xDB) it.next()).getUserImUid()))));
                                if (lValueOf2 != null) {
                                    jLongValue2 = lValueOf2.longValue() & FeatureFunctionMask.FORBID.getValue();
                                } else {
                                    jLongValue2 = 0;
                                }
                                arrayList.add(Long.valueOf(jLongValue2));
                            }
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                jLongValue3 |= ((Number) it2.next()).longValue();
                            }
                        }
                        return j2 + jLongValue3;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void LJI(FusionFeature feature, LifecycleOwner owner, Observer<Long> observer) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        MutableLiveData<Long> mutableLiveData = this.LIZIZ.get(feature);
        if (mutableLiveData != null) {
            mutableLiveData.observe(owner, observer);
        }
    }

    public static String LIZIZ(FusionFeature fusionFeature, List list, Long l) {
        XrParticipantFeature enableConfigMap;
        String cameraOffSwitch;
        Long lValueOf;
        XrParticipantFeature enableConfigMap2;
        String cameraFlipSwitch;
        Long lValueOf2;
        XrParticipantFeature enableConfigMap3;
        String makeupPanel;
        Long lValueOf3;
        XrParticipantFeature enableConfigMap4;
        String effectPanel;
        Long lValueOf4;
        XrParticipantFeature enableConfigMap5;
        String effectPlay;
        Long lValueOf5;
        XrParticipantFeature enableConfigMap6;
        String preJoin;
        Long lValueOf6;
        XrParticipantFeature enableConfigMap7;
        String invite;
        Long lValueOf7;
        XrParticipantFeature enableConfigMap8;
        String rtvGame;
        Long lValueOf8;
        XrParticipantFeature enableConfigMap9;
        String rtvFeed;
        Long lValueOf9;
        XrParticipantFeature enableConfigMap10;
        String groupCalleePreJoin;
        Long lValueOf10;
        XrParticipantFeature enableConfigMap11;
        String supportRtm;
        Long lValueOf11;
        XrParticipantFeature enableConfigMap12;
        String showAvatar;
        Long lValueOf12;
        XrParticipantFeature enableConfigMap13;
        String supportLive;
        Long lValueOf13;
        XrParticipantFeature enableConfigMap14;
        String supportApply;
        Long lValueOf14;
        XrParticipantFeature enableConfigMap15;
        String supportSpeed;
        Long lValueOf15;
        XrParticipantFeature enableConfigMap16;
        String modifyMicStatus;
        Long lValueOf16;
        int i = C1815020xDt.LIZ[fusionFeature.ordinal()];
        Object obj = null;
        switch (i) {
            case 1:
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            long userImUid = ((InterfaceC1814580xDB) next).getUserImUid();
                            if (l == null) {
                                lValueOf = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf = l;
                            }
                            if ((lValueOf instanceof Long) && userImUid == lValueOf.longValue()) {
                                obj = next;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB != null && (enableConfigMap = interfaceC1814580xDB.getEnableConfigMap()) != null && (cameraOffSwitch = enableConfigMap.getCameraOffSwitch()) != null) {
                        return cameraOffSwitch;
                    }
                    return "0";
                }
                return "0";
            case 2:
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next2 = it2.next();
                            long userImUid2 = ((InterfaceC1814580xDB) next2).getUserImUid();
                            if (l == null) {
                                lValueOf2 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf2 = l;
                            }
                            if ((lValueOf2 instanceof Long) && userImUid2 == lValueOf2.longValue()) {
                                obj = next2;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB2 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB2 != null && (enableConfigMap2 = interfaceC1814580xDB2.getEnableConfigMap()) != null && (cameraFlipSwitch = enableConfigMap2.getCameraFlipSwitch()) != null) {
                        return cameraFlipSwitch;
                    }
                    return "0";
                }
                return "0";
            case 3:
                if (list != null) {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Object next3 = it3.next();
                            long userImUid3 = ((InterfaceC1814580xDB) next3).getUserImUid();
                            if (l == null) {
                                lValueOf3 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf3 = l;
                            }
                            if ((lValueOf3 instanceof Long) && userImUid3 == lValueOf3.longValue()) {
                                obj = next3;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB3 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB3 != null && (enableConfigMap3 = interfaceC1814580xDB3.getEnableConfigMap()) != null && (makeupPanel = enableConfigMap3.getMakeupPanel()) != null) {
                        return makeupPanel;
                    }
                    return "0";
                }
                return "0";
            case 4:
                if (list != null) {
                    Iterator it4 = list.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            Object next4 = it4.next();
                            long userImUid4 = ((InterfaceC1814580xDB) next4).getUserImUid();
                            if (l == null) {
                                lValueOf4 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf4 = l;
                            }
                            if ((lValueOf4 instanceof Long) && userImUid4 == lValueOf4.longValue()) {
                                obj = next4;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB4 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB4 != null && (enableConfigMap4 = interfaceC1814580xDB4.getEnableConfigMap()) != null && (effectPanel = enableConfigMap4.getEffectPanel()) != null) {
                        return effectPanel;
                    }
                    return "0";
                }
                return "0";
            case 5:
                if (list != null) {
                    Iterator it5 = list.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            Object next5 = it5.next();
                            long userImUid5 = ((InterfaceC1814580xDB) next5).getUserImUid();
                            if (l == null) {
                                lValueOf5 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf5 = l;
                            }
                            if ((lValueOf5 instanceof Long) && userImUid5 == lValueOf5.longValue()) {
                                obj = next5;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB5 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB5 != null && (enableConfigMap5 = interfaceC1814580xDB5.getEnableConfigMap()) != null && (effectPlay = enableConfigMap5.getEffectPlay()) != null) {
                        return effectPlay;
                    }
                    return "0";
                }
                return "0";
            case 6:
                if (list != null) {
                    Iterator it6 = list.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            Object next6 = it6.next();
                            long userImUid6 = ((InterfaceC1814580xDB) next6).getUserImUid();
                            if (l == null) {
                                lValueOf6 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf6 = l;
                            }
                            if ((lValueOf6 instanceof Long) && userImUid6 == lValueOf6.longValue()) {
                                obj = next6;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB6 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB6 != null && (enableConfigMap6 = interfaceC1814580xDB6.getEnableConfigMap()) != null && (preJoin = enableConfigMap6.getPreJoin()) != null) {
                        return preJoin;
                    }
                    return "0";
                }
                return "0";
            case 7:
                if (list != null) {
                    Iterator it7 = list.iterator();
                    while (true) {
                        if (it7.hasNext()) {
                            Object next7 = it7.next();
                            long userImUid7 = ((InterfaceC1814580xDB) next7).getUserImUid();
                            if (l == null) {
                                lValueOf7 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf7 = l;
                            }
                            if ((lValueOf7 instanceof Long) && userImUid7 == lValueOf7.longValue()) {
                                obj = next7;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB7 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB7 != null && (enableConfigMap7 = interfaceC1814580xDB7.getEnableConfigMap()) != null && (invite = enableConfigMap7.getInvite()) != null) {
                        return invite;
                    }
                    return "0";
                }
                return "0";
            case 8:
                if (list != null) {
                    Iterator it8 = list.iterator();
                    while (true) {
                        if (it8.hasNext()) {
                            Object next8 = it8.next();
                            long userImUid8 = ((InterfaceC1814580xDB) next8).getUserImUid();
                            if (l == null) {
                                lValueOf8 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf8 = l;
                            }
                            if ((lValueOf8 instanceof Long) && userImUid8 == lValueOf8.longValue()) {
                                obj = next8;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB8 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB8 != null && (enableConfigMap8 = interfaceC1814580xDB8.getEnableConfigMap()) != null && (rtvGame = enableConfigMap8.getRtvGame()) != null) {
                        return rtvGame;
                    }
                    return "0";
                }
                return "0";
            case 9:
                if (list != null) {
                    Iterator it9 = list.iterator();
                    while (true) {
                        if (it9.hasNext()) {
                            Object next9 = it9.next();
                            long userImUid9 = ((InterfaceC1814580xDB) next9).getUserImUid();
                            if (l == null) {
                                lValueOf9 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf9 = l;
                            }
                            if ((lValueOf9 instanceof Long) && userImUid9 == lValueOf9.longValue()) {
                                obj = next9;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB9 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB9 != null && (enableConfigMap9 = interfaceC1814580xDB9.getEnableConfigMap()) != null && (rtvFeed = enableConfigMap9.getRtvFeed()) != null) {
                        return rtvFeed;
                    }
                    return "0";
                }
                return "0";
            case 10:
                if (list != null) {
                    Iterator it10 = list.iterator();
                    while (true) {
                        if (it10.hasNext()) {
                            Object next10 = it10.next();
                            long userImUid10 = ((InterfaceC1814580xDB) next10).getUserImUid();
                            if (l == null) {
                                lValueOf10 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf10 = l;
                            }
                            if ((lValueOf10 instanceof Long) && userImUid10 == lValueOf10.longValue()) {
                                obj = next10;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB10 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB10 != null && (enableConfigMap10 = interfaceC1814580xDB10.getEnableConfigMap()) != null && (groupCalleePreJoin = enableConfigMap10.getGroupCalleePreJoin()) != null) {
                        return groupCalleePreJoin;
                    }
                    return "0";
                }
                return "0";
            case 11:
                if (list != null) {
                    Iterator it11 = list.iterator();
                    while (true) {
                        if (it11.hasNext()) {
                            Object next11 = it11.next();
                            long userImUid11 = ((InterfaceC1814580xDB) next11).getUserImUid();
                            if (l == null) {
                                lValueOf11 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf11 = l;
                            }
                            if ((lValueOf11 instanceof Long) && userImUid11 == lValueOf11.longValue()) {
                                obj = next11;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB11 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB11 != null && (enableConfigMap11 = interfaceC1814580xDB11.getEnableConfigMap()) != null && (supportRtm = enableConfigMap11.getSupportRtm()) != null) {
                        return supportRtm;
                    }
                    return "0";
                }
                return "0";
            case 12:
                if (list != null) {
                    Iterator it12 = list.iterator();
                    while (true) {
                        if (it12.hasNext()) {
                            Object next12 = it12.next();
                            long userImUid12 = ((InterfaceC1814580xDB) next12).getUserImUid();
                            if (l == null) {
                                lValueOf12 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf12 = l;
                            }
                            if ((lValueOf12 instanceof Long) && userImUid12 == lValueOf12.longValue()) {
                                obj = next12;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB12 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB12 != null && (enableConfigMap12 = interfaceC1814580xDB12.getEnableConfigMap()) != null && (showAvatar = enableConfigMap12.getShowAvatar()) != null) {
                        return showAvatar;
                    }
                    return "0";
                }
                return "0";
            case 13:
                if (list != null) {
                    Iterator it13 = list.iterator();
                    while (true) {
                        if (it13.hasNext()) {
                            Object next13 = it13.next();
                            long userImUid13 = ((InterfaceC1814580xDB) next13).getUserImUid();
                            if (l == null) {
                                lValueOf13 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf13 = l;
                            }
                            if ((lValueOf13 instanceof Long) && userImUid13 == lValueOf13.longValue()) {
                                obj = next13;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB13 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB13 != null && (enableConfigMap13 = interfaceC1814580xDB13.getEnableConfigMap()) != null && (supportLive = enableConfigMap13.getSupportLive()) != null) {
                        return supportLive;
                    }
                    return "0";
                }
                return "0";
            case 14:
                if (list != null) {
                    Iterator it14 = list.iterator();
                    while (true) {
                        if (it14.hasNext()) {
                            Object next14 = it14.next();
                            long userImUid14 = ((InterfaceC1814580xDB) next14).getUserImUid();
                            if (l == null) {
                                lValueOf14 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf14 = l;
                            }
                            if ((lValueOf14 instanceof Long) && userImUid14 == lValueOf14.longValue()) {
                                obj = next14;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB14 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB14 != null && (enableConfigMap14 = interfaceC1814580xDB14.getEnableConfigMap()) != null && (supportApply = enableConfigMap14.getSupportApply()) != null) {
                        return supportApply;
                    }
                    return "0";
                }
                return "0";
            case 15:
                if (list != null) {
                    Iterator it15 = list.iterator();
                    while (true) {
                        if (it15.hasNext()) {
                            Object next15 = it15.next();
                            long userImUid15 = ((InterfaceC1814580xDB) next15).getUserImUid();
                            if (l == null) {
                                lValueOf15 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf15 = l;
                            }
                            if ((lValueOf15 instanceof Long) && userImUid15 == lValueOf15.longValue()) {
                                obj = next15;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB15 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB15 != null && (enableConfigMap15 = interfaceC1814580xDB15.getEnableConfigMap()) != null && (supportSpeed = enableConfigMap15.getSupportSpeed()) != null) {
                        return supportSpeed;
                    }
                    return "0";
                }
                return "0";
            case 16:
                if (list != null) {
                    Iterator it16 = list.iterator();
                    while (true) {
                        if (it16.hasNext()) {
                            Object next16 = it16.next();
                            long userImUid16 = ((InterfaceC1814580xDB) next16).getUserImUid();
                            if (l == null) {
                                lValueOf16 = Long.valueOf(XrUserManager.LIZJ());
                            } else {
                                lValueOf16 = l;
                            }
                            if ((lValueOf16 instanceof Long) && userImUid16 == lValueOf16.longValue()) {
                                obj = next16;
                            }
                        }
                    }
                    InterfaceC1814580xDB interfaceC1814580xDB16 = (InterfaceC1814580xDB) obj;
                    if (interfaceC1814580xDB16 != null && (enableConfigMap16 = interfaceC1814580xDB16.getEnableConfigMap()) != null && (modifyMicStatus = enableConfigMap16.getModifyMicStatus()) != null) {
                        return modifyMicStatus;
                    }
                    return "0";
                }
                return "0";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
