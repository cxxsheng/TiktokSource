package org.eclipse.mat.snapshot.model;

import java.io.Serializable;
import org.eclipse.mat.internal.Messages;
import org.eclipse.mat.util.MessageUtil;

/* loaded from: classes49.dex */
public abstract class GCRootInfo implements Serializable {
    public static final String[] TYPE_STRING = {MessageUtil.format(Messages.GCRootInfo_Unkown, new Object[0]), MessageUtil.format(Messages.GCRootInfo_SystemClass, new Object[0]), MessageUtil.format(Messages.GCRootInfo_JNILocal, new Object[0]), MessageUtil.format(Messages.GCRootInfo_JNIGlobal, new Object[0]), MessageUtil.format(Messages.GCRootInfo_ThreadBlock, new Object[0]), MessageUtil.format(Messages.GCRootInfo_BusyMonitor, new Object[0]), MessageUtil.format(Messages.GCRootInfo_JavaLocal, new Object[0]), MessageUtil.format(Messages.GCRootInfo_NativeStack, new Object[0]), MessageUtil.format(Messages.GCRootInfo_Thread, new Object[0]), MessageUtil.format(Messages.GCRootInfo_Finalizable, new Object[0]), MessageUtil.format(Messages.GCRootInfo_Unfinalized, new Object[0]), MessageUtil.format(Messages.GCRootInfo_Unreachable, new Object[0])};
    public static final long serialVersionUID = 2;
    public long contextAddress;
    public int contextId;
    public long objectAddress;
    public int objectId;
    public int type;

    public interface Type {
    }

    public long getContextAddress() {
        return this.contextAddress;
    }

    public int getContextId() {
        return this.contextId;
    }

    public long getObjectAddress() {
        return this.objectAddress;
    }

    public int getObjectId() {
        return this.objectId;
    }

    public int getType() {
        return this.type;
    }

    public static String getTypeAsString(int i) {
        int i2 = 0;
        while (true) {
            String[] strArr = TYPE_STRING;
            if (i2 < strArr.length) {
                if (((1 << i2) & i) != 0) {
                    return strArr[i2];
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public static String getTypeSetAsString(GCRootInfo[] gCRootInfoArr) {
        int type = 0;
        for (GCRootInfo gCRootInfo : gCRootInfoArr) {
            type |= gCRootInfo.getType();
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        int i = 0;
        while (true) {
            String[] strArr = TYPE_STRING;
            if (i < strArr.length) {
                int i2 = 1 << i;
                if ((i2 & type) != 0) {
                    if (!z) {
                        sb.append(", ");
                    } else {
                        if (i2 == type) {
                            return strArr[i];
                        }
                        z = false;
                    }
                    sb.append(strArr[i]);
                }
                i++;
            } else {
                return sb.toString();
            }
        }
    }

    public GCRootInfo(long j, long j2, int i) {
        this.objectAddress = j;
        this.contextAddress = j2;
        this.type = i;
    }
}
