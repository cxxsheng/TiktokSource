package com.samsung.sdk.sperf;

import com.GlobalProxyLancet;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes49.dex */
public class BoostLevelControl {
    public static int boostResourceCount;
    public static BoostResource[] boostResources = new BoostResource[11];
    public static BoostLevelControl instance;
    public static boolean isBoostLevelIntialized;
    public HashMap<Integer, BoostObject> scenarioBoostObjectMap = new HashMap<>();

    public BoostLevelControl(SessionControl sessionControl) throws IOException {
        DataOutputStream dataOutputStream;
        DataInputStream dataInputStream;
        int[] iArr = {64532198, 64532198, 64532198, 64532198, 64532198};
        int[] iArr2 = {64532198, 64532198, 64532198, 64532198, 64532198};
        int[] iArr3 = {64532198, 64532198, 64532198, 64532198, 64532198};
        int[] iArr4 = {64532198, 64532198, 64532198, 64532198, 64532198};
        int[] iArr5 = {64532198, 64532198, 64532198, 64532198, 64532198};
        int[] iArr6 = {64532198, 64532198, 64532198, 64532198, 64532198};
        int[] iArr7 = {0, 4};
        int[] iArr8 = {-20, -10, 0, 10, 20};
        int i = -1;
        try {
            dataOutputStream = sessionControl.getDataOutputStream();
            dataInputStream = sessionControl.getDataInputStream();
        } catch (IOException e) {
            e = e;
        }
        if (dataOutputStream == null || dataInputStream == null) {
            return;
        }
        dataOutputStream.writeInt(Integer.reverseBytes(10));
        dataOutputStream.flush();
        Integer.reverseBytes(dataInputStream.readInt());
        Integer.reverseBytes(dataInputStream.readInt());
        Integer.reverseBytes(dataInputStream.readInt());
        int iReverseBytes = Integer.reverseBytes(dataInputStream.readInt());
        iReverseBytes = iReverseBytes == -1 ? 99999999 : iReverseBytes;
        int i2 = 0;
        do {
            try {
                iArr[i2] = Integer.reverseBytes(dataInputStream.readInt());
                i2++;
            } catch (IOException e2) {
                e = e2;
                i = iReverseBytes;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                setBoostResource(6, iArr7, i);
                setBoostResource(7, iArr7, 99999999);
                setBoostResource(8, new int[]{70, 74, 30}, i);
                setBoostResource(9, iArr8, i);
                setBoostResource(10, new int[]{1}, i);
                boostResources[8].setDefaultLevel(0);
                boostResources[9].setDefaultLevel(2);
                initScenarioBoostObject();
                isBoostLevelIntialized = true;
            }
        } while (i2 < 5);
        int i3 = 0;
        do {
            iArr3[i3] = Integer.reverseBytes(dataInputStream.readInt());
            i3++;
        } while (i3 < 5);
        int i4 = 0;
        do {
            iArr5[i4] = Integer.reverseBytes(dataInputStream.readInt());
            i4++;
        } while (i4 < 5);
        setBoostResource(0, iArr, iReverseBytes);
        setBoostResource(2, iArr3, iReverseBytes);
        setBoostResource(4, iArr5, iReverseBytes);
        int iReverseBytes2 = Integer.reverseBytes(dataInputStream.readInt());
        int iReverseBytes3 = Integer.reverseBytes(dataInputStream.readInt());
        int iReverseBytes4 = Integer.reverseBytes(dataInputStream.readInt());
        iReverseBytes = Integer.reverseBytes(dataInputStream.readInt());
        i = iReverseBytes == -1 ? 99999999 : iReverseBytes;
        int i5 = 0;
        do {
            iArr2[i5] = Integer.reverseBytes(dataInputStream.readInt());
            i5++;
        } while (i5 < 5);
        int i6 = 0;
        do {
            iArr4[i6] = Integer.reverseBytes(dataInputStream.readInt());
            i6++;
        } while (i6 < 5);
        int i7 = 0;
        do {
            iArr6[i7] = Integer.reverseBytes(dataInputStream.readInt());
            i7++;
        } while (i7 < 5);
        setBoostResource(1, iArr2, i);
        setBoostResource(3, iArr4, i);
        setBoostResource(5, iArr6, i);
        SPerfUtil.log("Get message : ");
        SPerfUtil.log("numCpuLevels = " + iReverseBytes2 + ", numGpuLevels = " + iReverseBytes3 + ", numBusLevels = " + iReverseBytes4);
        SPerfUtil.log("cpus : " + iArr2[0] + " " + iArr2[1] + " " + iArr2[2] + " " + iArr2[3] + " " + iArr2[4]);
        SPerfUtil.log("gpus : " + iArr4[0] + " " + iArr4[1] + " " + iArr4[2] + " " + iArr4[3] + " " + iArr4[4]);
        SPerfUtil.log("buses: " + iArr6[0] + " " + iArr6[1] + " " + iArr6[2] + " " + iArr6[3] + " " + iArr6[4]);
        setBoostResource(6, iArr7, i);
        setBoostResource(7, iArr7, 99999999);
        setBoostResource(8, new int[]{70, 74, 30}, i);
        setBoostResource(9, iArr8, i);
        setBoostResource(10, new int[]{1}, i);
        boostResources[8].setDefaultLevel(0);
        boostResources[9].setDefaultLevel(2);
        initScenarioBoostObject();
        isBoostLevelIntialized = true;
    }

    public static BoostLevelControl createInstance(SessionControl sessionControl) {
        if (instance == null) {
            instance = new BoostLevelControl(sessionControl);
            if (!isBoostLevelIntialized || boostResourceCount <= 0) {
                instance = null;
            }
        }
        return instance;
    }

    public static BoostResource getBoostResource(int i) {
        if (i < 0 || i >= 11) {
            return null;
        }
        return boostResources[i];
    }

    public static int getRealBoostLevel(int i, int i2) {
        if (instance != null && i2 >= 0 && i2 < 11) {
            return boostResources[i2].getRealBoostLevel(i);
        }
        return -1;
    }

    public static int getRealBoostLevel(BoostObject boostObject, int i) {
        if (instance != null && i >= 0 && i < 11) {
            return boostResources[i].getRealBoostLevel(boostObject.getLevel(i));
        }
        return -1;
    }

    private void initScenarioBoostObject() {
        BoostObject boostObject = new BoostObject();
        boostObject.update(0, 2, 64532198);
        boostObject.update(6, 1, 64532198);
        this.scenarioBoostObjectMap.put(64, boostObject);
        BoostObject boostObject2 = new BoostObject();
        boostObject2.update(2, 2, 64532198);
        this.scenarioBoostObjectMap.put(128, boostObject2);
        BoostObject boostObject3 = new BoostObject();
        boostObject3.update(4, 2, 64532198);
        this.scenarioBoostObjectMap.put(256, boostObject3);
    }

    public static int setBoostResource(int i, int[] iArr, int i2) {
        if (i < 0 || i >= 11 || boostResources[i] != null) {
            return -1;
        }
        SPerfUtil.log("====setBoostResource==== type : " + i);
        boostResourceCount = boostResourceCount + 1;
        boostResources[i] = new BoostResource(iArr, i2);
        return boostResourceCount;
    }

    public BoostObject getBoostObjectByScenario(int i, int i2) {
        int i3 = 64;
        BoostObject boostObject = null;
        do {
            if ((i3 & i) == i3) {
                BoostObject boostObject2 = this.scenarioBoostObjectMap.get(Integer.valueOf(i3));
                if (boostObject2 != null) {
                    if (boostObject == null) {
                        boostObject = new BoostObject();
                    }
                } else if (boostObject != null) {
                }
                if (!boostObject.combineBoostObject(boostObject2)) {
                    return null;
                }
            }
            i3 <<= 1;
        } while (i3 <= 256);
        if (boostObject == null) {
            return null;
        }
        int i4 = 0;
        do {
            int level = boostObject.getLevel(i4);
            if (level != 64532198) {
                boostObject.update(i4, level, i2);
            }
            i4++;
        } while (i4 < 11);
        return boostObject;
    }

    public int updateBoost(int i, int i2, int i3, BoostObject boostObject) {
        BoostResource boostResource;
        StringBuilder sb;
        if (i >= 0) {
            BoostResource[] boostResourceArr = boostResources;
            if (i >= boostResourceArr.length || boostObject == null || (boostResource = boostResourceArr[i]) == null) {
                return -1;
            }
            int iAdjustLevel = boostResource.adjustLevel(i2);
            int iAdjustTimeout = boostResources[i].adjustTimeout(i3);
            if (iAdjustLevel != i2) {
                sb = new StringBuilder("Requested Boost Level is not available : ");
                sb.append(i2);
            } else {
                if (iAdjustTimeout == i3) {
                    return boostObject.update(i, iAdjustLevel, iAdjustTimeout);
                }
                sb = new StringBuilder("Requested Boost timeout is not available : ");
                sb.append(i3);
            }
            SPerfUtil.log(sb.toString());
            return -1;
        }
        return -1;
    }
}
