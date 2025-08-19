package org.eclipse.mat.snapshot;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes49.dex */
public class SnapshotInfo implements Serializable {
    public static final long serialVersionUID = 4;
    public Date creationDate;
    public int identifierSize;
    public String jvmInfo;
    public int numberOfClassLoaders;
    public int numberOfClasses;
    public int numberOfGCRoots;
    public int numberOfObjects;
    public String path;
    public String prefix;
    public Map<String, Serializable> properties;
    public long usedHeapSize;

    public int getIdentifierSize() {
        return this.identifierSize;
    }

    public String getJvmInfo() {
        return this.jvmInfo;
    }

    public int getNumberOfClassLoaders() {
        return this.numberOfClassLoaders;
    }

    public int getNumberOfClasses() {
        return this.numberOfClasses;
    }

    public int getNumberOfGCRoots() {
        return this.numberOfGCRoots;
    }

    public int getNumberOfObjects() {
        return this.numberOfObjects;
    }

    public String getPath() {
        return this.path;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public long getUsedHeapSize() {
        return this.usedHeapSize;
    }

    public Date getCreationDate() {
        if (this.creationDate != null) {
            return new Date(this.creationDate.getTime());
        }
        return null;
    }

    public String toString() {
        return "Path: " + this.path + "\r\nJVM Info: " + this.jvmInfo + "\r\nIdentifier Size: " + this.identifierSize + "\r\nCreation Date: " + this.creationDate + "\r\nNumber of Objects: " + this.numberOfObjects + "\r\nNumber of GC roots: " + this.numberOfGCRoots + "\r\nNumber of Classes: " + this.numberOfClasses + "\r\nNumber of ClassLoaders: " + this.numberOfClassLoaders + "\r\nUsed Heap Size: " + this.usedHeapSize;
    }

    public Serializable getProperty(String str) {
        return this.properties.get(str);
    }

    public static String prefix(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            return str.substring(0, iLastIndexOf + 1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('.');
        return StringBuilderCache.release(sb);
    }

    public Serializable setProperty(String str, Serializable serializable) {
        return this.properties.put(str, serializable);
    }

    public SnapshotInfo(String str, String str2, int i, Date date, int i2, int i3, int i4, int i5, long j) {
        this(str, prefix(str), str2, i, date, i2, i3, i4, i5, j);
    }

    public SnapshotInfo(String str, String str2, String str3, int i, Date date, int i2, int i3, int i4, int i5, long j) {
        Date date2;
        this.path = str;
        this.prefix = str2;
        this.jvmInfo = str3;
        this.identifierSize = i;
        if (date != null) {
            date2 = new Date(date.getTime());
        } else {
            date2 = null;
        }
        this.creationDate = date2;
        this.numberOfObjects = i2;
        this.numberOfGCRoots = i3;
        this.numberOfClasses = i4;
        this.numberOfClassLoaders = i5;
        this.usedHeapSize = j;
        this.properties = new HashMap();
    }
}
