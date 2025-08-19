package com.bytedance.keva.ext.fast;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.List;

/* loaded from: classes21.dex */
public interface KevaMultiProcessFastAIDL extends IInterface {

    public static class Default implements KevaMultiProcessFastAIDL {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public ValueWrapper[] buildNewMap(String str, boolean z, boolean z2) {
            return null;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void clear(String str, boolean z, boolean z2) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public boolean contains(String str, boolean z, boolean z2, String str2) {
            return false;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public int count(String str, boolean z, boolean z2) {
            return 0;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void dump(String str, boolean z, boolean z2) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void erase(String str, boolean z, boolean z2, String str2) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public ValueWrapper[] getAll(String str, boolean z, boolean z2) {
            return null;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public boolean getBoolean(String str, boolean z, boolean z2, String str2, boolean z3) {
            return false;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public byte[] getBytes(String str, boolean z, boolean z2, String str2, byte[] bArr) {
            return null;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public byte[] getBytesJustDisk(String str, boolean z, boolean z2, String str2, byte[] bArr) {
            return null;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public double getDouble(String str, boolean z, boolean z2, String str2, double d) {
            return 0.0d;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public float getFloat(String str, boolean z, boolean z2, String str2, float f) {
            return 0.0f;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public int getInt(String str, boolean z, boolean z2, String str2, int i) {
            return 0;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public long getLong(String str, boolean z, boolean z2, String str2, long j) {
            return 0L;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public String getString(String str, boolean z, boolean z2, String str2, String str3) {
            return null;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public String[] getStringArray(String str, boolean z, boolean z2, String str2, String[] strArr) {
            return null;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public String[] getStringArrayJustDisk(String str, boolean z, boolean z2, String str2, String[] strArr) {
            return null;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public String getStringJustDisk(String str, boolean z, boolean z2, String str2, String str3) {
            return null;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public List<String> getStringSet(String str, boolean z, boolean z2, String str2, List<String> list) {
            return null;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public List<String> getStringSetJustDisk(String str, boolean z, boolean z2, String str2, List<String> list) {
            return null;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void init(String str, boolean z, boolean z2) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeBoolean(String str, boolean z, boolean z2, String str2, boolean z3) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeBytes(String str, boolean z, boolean z2, String str2, byte[] bArr) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeBytesJustDisk(String str, boolean z, boolean z2, String str2, byte[] bArr) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeDouble(String str, boolean z, boolean z2, String str2, double d) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeFloat(String str, boolean z, boolean z2, String str2, float f) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeInt(String str, boolean z, boolean z2, String str2, int i) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeLong(String str, boolean z, boolean z2, String str2, long j) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeString(String str, boolean z, boolean z2, String str2, String str3) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeStringArray(String str, boolean z, boolean z2, String str2, String[] strArr) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeStringArrayJustDisk(String str, boolean z, boolean z2, String str2, String[] strArr) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeStringJustDisk(String str, boolean z, boolean z2, String str2, String str3) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeStringSet(String str, boolean z, boolean z2, String str2, List<String> list) {
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeStringSetJustDisk(String str, boolean z, boolean z2, String str2, List<String> list) {
        }
    }

    public static abstract class Stub extends Binder implements KevaMultiProcessFastAIDL {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class Proxy implements KevaMultiProcessFastAIDL {
            public static KevaMultiProcessFastAIDL sDefaultImpl;
            public IBinder mRemote;

            public String getInterfaceDescriptor() {
                return "com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public ValueWrapper[] buildNewMap(String str, boolean z, boolean z2) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(34, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().buildNewMap(str, z, z2);
                    }
                    parcelObtain2.readException();
                    return (ValueWrapper[]) parcelObtain2.createTypedArray(ValueWrapper.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void clear(String str, boolean z, boolean z2) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(16, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().clear(str, z, z2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public int count(String str, boolean z, boolean z2) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(18, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().count(str, z, z2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void dump(String str, boolean z, boolean z2) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(17, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().dump(str, z, z2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public ValueWrapper[] getAll(String str, boolean z, boolean z2) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(33, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAll(str, z, z2);
                    }
                    parcelObtain2.readException();
                    return (ValueWrapper[]) parcelObtain2.createTypedArray(ValueWrapper.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void init(String str, boolean z, boolean z2) {
                int i;
                int i2;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (z2) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().init(str, z, z2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public boolean contains(String str, boolean z, boolean z2, String str2) {
                int i;
                int i2;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    boolean z3 = true;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (z2) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(32, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().contains(str, z, z2, str2);
                    }
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() == 0) {
                        z3 = false;
                    }
                    return z3;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void erase(String str, boolean z, boolean z2, String str2) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(15, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().erase(str, z, z2, str2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public boolean getBoolean(String str, boolean z, boolean z2, String str2, boolean z3) {
                int i;
                int i2;
                int i3;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    boolean z4 = true;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (z2) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    if (z3) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    parcelObtain.writeInt(i3);
                    if (!this.mRemote.transact(23, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getBoolean(str, z, z2, str2, z3);
                    }
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() == 0) {
                        z4 = false;
                    }
                    return z4;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public byte[] getBytes(String str, boolean z, boolean z2, String str2, byte[] bArr) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeByteArray(bArr);
                    if (!this.mRemote.transact(24, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getBytes(str, z, z2, str2, bArr);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createByteArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public byte[] getBytesJustDisk(String str, boolean z, boolean z2, String str2, byte[] bArr) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeByteArray(bArr);
                    if (!this.mRemote.transact(31, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getBytesJustDisk(str, z, z2, str2, bArr);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createByteArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public double getDouble(String str, boolean z, boolean z2, String str2, double d) throws Throwable {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeDouble(d);
                    try {
                        if (!this.mRemote.transact(21, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                            double d2 = Stub.getDefaultImpl().getDouble(str, z, z2, str2, d);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                            return d2;
                        }
                        parcelObtain2.readException();
                        double d3 = parcelObtain2.readDouble();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return d3;
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public float getFloat(String str, boolean z, boolean z2, String str2, float f) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeFloat(f);
                    if (!this.mRemote.transact(22, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getFloat(str, z, z2, str2, f);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readFloat();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public int getInt(String str, boolean z, boolean z2, String str2, int i) {
                int i2;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i3 = 1;
                    if (z) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    if (!z2) {
                        i3 = 0;
                    }
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(19, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getInt(str, z, z2, str2, i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public long getLong(String str, boolean z, boolean z2, String str2, long j) throws Throwable {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeLong(j);
                    try {
                        if (!this.mRemote.transact(20, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                            long j2 = Stub.getDefaultImpl().getLong(str, z, z2, str2, j);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                            return j2;
                        }
                        parcelObtain2.readException();
                        long j3 = parcelObtain2.readLong();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return j3;
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public String getString(String str, boolean z, boolean z2, String str2, String str3) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(27, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getString(str, z, z2, str2, str3);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public String[] getStringArray(String str, boolean z, boolean z2, String str2, String[] strArr) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStringArray(strArr);
                    if (!this.mRemote.transact(26, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getStringArray(str, z, z2, str2, strArr);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public String[] getStringArrayJustDisk(String str, boolean z, boolean z2, String str2, String[] strArr) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStringArray(strArr);
                    if (!this.mRemote.transact(29, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getStringArrayJustDisk(str, z, z2, str2, strArr);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public String getStringJustDisk(String str, boolean z, boolean z2, String str2, String str3) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(28, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getStringJustDisk(str, z, z2, str2, str3);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public List<String> getStringSet(String str, boolean z, boolean z2, String str2, List<String> list) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStringList(list);
                    if (!this.mRemote.transact(25, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getStringSet(str, z, z2, str2, list);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public List<String> getStringSetJustDisk(String str, boolean z, boolean z2, String str2, List<String> list) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStringList(list);
                    if (!this.mRemote.transact(30, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getStringSetJustDisk(str, z, z2, str2, list);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void storeBoolean(String str, boolean z, boolean z2, String str2, boolean z3) {
                int i;
                int i2;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i3 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (z2) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    if (!z3) {
                        i3 = 0;
                    }
                    parcelObtain.writeInt(i3);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().storeBoolean(str, z, z2, str2, z3);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void storeBytes(String str, boolean z, boolean z2, String str2, byte[] bArr) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeByteArray(bArr);
                    if (!this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().storeBytes(str, z, z2, str2, bArr);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void storeBytesJustDisk(String str, boolean z, boolean z2, String str2, byte[] bArr) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeByteArray(bArr);
                    if (!this.mRemote.transact(14, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().storeBytesJustDisk(str, z, z2, str2, bArr);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void storeDouble(String str, boolean z, boolean z2, String str2, double d) throws Throwable {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeDouble(d);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().storeDouble(str, z, z2, str2, d);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void storeFloat(String str, boolean z, boolean z2, String str2, float f) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeFloat(f);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().storeFloat(str, z, z2, str2, f);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void storeInt(String str, boolean z, boolean z2, String str2, int i) {
                int i2;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i3 = 1;
                    if (z) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    if (!z2) {
                        i3 = 0;
                    }
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().storeInt(str, z, z2, str2, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void storeLong(String str, boolean z, boolean z2, String str2, long j) throws Throwable {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeLong(j);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().storeLong(str, z, z2, str2, j);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void storeString(String str, boolean z, boolean z2, String str2, String str3) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().storeString(str, z, z2, str2, str3);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void storeStringArray(String str, boolean z, boolean z2, String str2, String[] strArr) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStringArray(strArr);
                    if (!this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().storeStringArray(str, z, z2, str2, strArr);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void storeStringArrayJustDisk(String str, boolean z, boolean z2, String str2, String[] strArr) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStringArray(strArr);
                    if (!this.mRemote.transact(12, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().storeStringArrayJustDisk(str, z, z2, str2, strArr);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void storeStringJustDisk(String str, boolean z, boolean z2, String str2, String str3) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().storeStringJustDisk(str, z, z2, str2, str3);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void storeStringSet(String str, boolean z, boolean z2, String str2, List<String> list) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStringList(list);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().storeStringSet(str, z, z2, str2, list);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
            public void storeStringSetJustDisk(String str, boolean z, boolean z2, String str2, List<String> list) {
                int i;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                    parcelObtain.writeString(str);
                    int i2 = 1;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!z2) {
                        i2 = 0;
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStringList(list);
                    if (!this.mRemote.transact(13, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().storeStringSetJustDisk(str, z, z2, str2, list);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static KevaMultiProcessFastAIDL getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public Stub() {
            attachInterface(this, "com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
        }

        public static KevaMultiProcessFastAIDL asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof KevaMultiProcessFastAIDL)) {
                return (KevaMultiProcessFastAIDL) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static boolean setDefaultImpl(KevaMultiProcessFastAIDL kevaMultiProcessFastAIDL) {
            if (Proxy.sDefaultImpl == null) {
                if (kevaMultiProcessFastAIDL != null) {
                    Proxy.sDefaultImpl = kevaMultiProcessFastAIDL;
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("setDefaultImpl() called twice");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            boolean z18;
            boolean z19;
            boolean z20;
            boolean z21;
            boolean z22;
            boolean z23;
            boolean z24;
            boolean z25;
            boolean z26;
            boolean z27;
            boolean z28;
            boolean z29;
            boolean z30;
            boolean z31;
            boolean z32;
            boolean z33;
            boolean z34;
            boolean z35;
            boolean z36;
            boolean z37;
            boolean z38;
            boolean z39;
            boolean z40;
            boolean z41;
            boolean z42;
            boolean z43;
            boolean z44;
            boolean z45;
            boolean z46;
            boolean z47;
            boolean z48;
            boolean z49;
            boolean z50;
            boolean z51;
            boolean z52;
            boolean z53;
            boolean z54;
            boolean z55;
            boolean z56;
            boolean z57;
            boolean z58;
            boolean z59;
            boolean z60;
            boolean z61;
            boolean z62;
            if (i != 1598968902) {
                boolean z63 = false;
                switch (i) {
                    case 1:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (parcel.readInt() != 0) {
                            z63 = true;
                        }
                        init(string, z, z63);
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string2 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        storeFloat(string2, z2, z3, parcel.readString(), parcel.readFloat());
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string3 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        String string4 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        storeBoolean(string3, z4, z5, string4, z6);
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string5 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        storeInt(string5, z7, z8, parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string6 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        storeLong(string6, z9, z10, parcel.readString(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string7 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        storeDouble(string7, z11, z12, parcel.readString(), parcel.readDouble());
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string8 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        storeString(string8, z13, z14, parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string9 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        storeStringSet(string9, z15, z16, parcel.readString(), parcel.createStringArrayList());
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string10 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        storeStringArray(string10, z17, z18, parcel.readString(), parcel.createStringArray());
                        parcel2.writeNoException();
                        return true;
                    case 10:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string11 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        storeBytes(string11, z19, z20, parcel.readString(), parcel.createByteArray());
                        parcel2.writeNoException();
                        return true;
                    case 11:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string12 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        storeStringJustDisk(string12, z21, z22, parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 12:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string13 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z24 = true;
                        } else {
                            z24 = false;
                        }
                        storeStringArrayJustDisk(string13, z23, z24, parcel.readString(), parcel.createStringArray());
                        parcel2.writeNoException();
                        return true;
                    case 13:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string14 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z26 = true;
                        } else {
                            z26 = false;
                        }
                        storeStringSetJustDisk(string14, z25, z26, parcel.readString(), parcel.createStringArrayList());
                        parcel2.writeNoException();
                        return true;
                    case 14:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string15 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z27 = true;
                        } else {
                            z27 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z28 = true;
                        } else {
                            z28 = false;
                        }
                        storeBytesJustDisk(string15, z27, z28, parcel.readString(), parcel.createByteArray());
                        parcel2.writeNoException();
                        return true;
                    case 15:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string16 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z29 = true;
                        } else {
                            z29 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z63 = true;
                        }
                        erase(string16, z29, z63, parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 16:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string17 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z30 = true;
                        } else {
                            z30 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z63 = true;
                        }
                        clear(string17, z30, z63);
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string18 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z31 = true;
                        } else {
                            z31 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z63 = true;
                        }
                        dump(string18, z31, z63);
                        parcel2.writeNoException();
                        return true;
                    case 18:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string19 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z32 = true;
                        } else {
                            z32 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z63 = true;
                        }
                        int iCount = count(string19, z32, z63);
                        parcel2.writeNoException();
                        parcel2.writeInt(iCount);
                        return true;
                    case 19:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string20 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z33 = true;
                        } else {
                            z33 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z34 = true;
                        } else {
                            z34 = false;
                        }
                        int i3 = getInt(string20, z33, z34, parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(i3);
                        return true;
                    case 20:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string21 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z35 = true;
                        } else {
                            z35 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z36 = true;
                        } else {
                            z36 = false;
                        }
                        long j = getLong(string21, z35, z36, parcel.readString(), parcel.readLong());
                        parcel2.writeNoException();
                        parcel2.writeLong(j);
                        return true;
                    case 21:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string22 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z37 = true;
                        } else {
                            z37 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z38 = true;
                        } else {
                            z38 = false;
                        }
                        double d = getDouble(string22, z37, z38, parcel.readString(), parcel.readDouble());
                        parcel2.writeNoException();
                        parcel2.writeDouble(d);
                        return true;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string23 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z39 = true;
                        } else {
                            z39 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z40 = true;
                        } else {
                            z40 = false;
                        }
                        float f = getFloat(string23, z39, z40, parcel.readString(), parcel.readFloat());
                        parcel2.writeNoException();
                        parcel2.writeFloat(f);
                        return true;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string24 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z41 = true;
                        } else {
                            z41 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z42 = true;
                        } else {
                            z42 = false;
                        }
                        String string25 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z43 = true;
                        } else {
                            z43 = false;
                        }
                        boolean z64 = getBoolean(string24, z41, z42, string25, z43);
                        parcel2.writeNoException();
                        parcel2.writeInt(z64 ? 1 : 0);
                        return true;
                    case 24:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string26 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z44 = true;
                        } else {
                            z44 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z45 = true;
                        } else {
                            z45 = false;
                        }
                        byte[] bytes = getBytes(string26, z44, z45, parcel.readString(), parcel.createByteArray());
                        parcel2.writeNoException();
                        parcel2.writeByteArray(bytes);
                        return true;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string27 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z46 = true;
                        } else {
                            z46 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z47 = true;
                        } else {
                            z47 = false;
                        }
                        List<String> stringSet = getStringSet(string27, z46, z47, parcel.readString(), parcel.createStringArrayList());
                        parcel2.writeNoException();
                        parcel2.writeStringList(stringSet);
                        return true;
                    case 26:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string28 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z48 = true;
                        } else {
                            z48 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z49 = true;
                        } else {
                            z49 = false;
                        }
                        String[] stringArray = getStringArray(string28, z48, z49, parcel.readString(), parcel.createStringArray());
                        parcel2.writeNoException();
                        parcel2.writeStringArray(stringArray);
                        return true;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string29 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z50 = true;
                        } else {
                            z50 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z51 = true;
                        } else {
                            z51 = false;
                        }
                        String string30 = getString(string29, z50, z51, parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(string30);
                        return true;
                    case 28:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string31 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z52 = true;
                        } else {
                            z52 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z53 = true;
                        } else {
                            z53 = false;
                        }
                        String stringJustDisk = getStringJustDisk(string31, z52, z53, parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(stringJustDisk);
                        return true;
                    case 29:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string32 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z54 = true;
                        } else {
                            z54 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z55 = true;
                        } else {
                            z55 = false;
                        }
                        String[] stringArrayJustDisk = getStringArrayJustDisk(string32, z54, z55, parcel.readString(), parcel.createStringArray());
                        parcel2.writeNoException();
                        parcel2.writeStringArray(stringArrayJustDisk);
                        return true;
                    case 30:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string33 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z56 = true;
                        } else {
                            z56 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z57 = true;
                        } else {
                            z57 = false;
                        }
                        List<String> stringSetJustDisk = getStringSetJustDisk(string33, z56, z57, parcel.readString(), parcel.createStringArrayList());
                        parcel2.writeNoException();
                        parcel2.writeStringList(stringSetJustDisk);
                        return true;
                    case 31:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string34 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z58 = true;
                        } else {
                            z58 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z59 = true;
                        } else {
                            z59 = false;
                        }
                        byte[] bytesJustDisk = getBytesJustDisk(string34, z58, z59, parcel.readString(), parcel.createByteArray());
                        parcel2.writeNoException();
                        parcel2.writeByteArray(bytesJustDisk);
                        return true;
                    case 32:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string35 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z60 = true;
                        } else {
                            z60 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z63 = true;
                        }
                        boolean zContains = contains(string35, z60, z63, parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(zContains ? 1 : 0);
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string36 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z61 = true;
                        } else {
                            z61 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z63 = true;
                        }
                        ValueWrapper[] all = getAll(string36, z61, z63);
                        parcel2.writeNoException();
                        parcel2.writeTypedArray(all, 1);
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        parcel.enforceInterface("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
                        String string37 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z62 = true;
                        } else {
                            z62 = false;
                        }
                        if (parcel.readInt() != 0) {
                            z63 = true;
                        }
                        ValueWrapper[] valueWrapperArrBuildNewMap = buildNewMap(string37, z62, z63);
                        parcel2.writeNoException();
                        parcel2.writeTypedArray(valueWrapperArrBuildNewMap, 1);
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            }
            parcel2.writeString("com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL");
            return true;
        }
    }

    ValueWrapper[] buildNewMap(String str, boolean z, boolean z2);

    void clear(String str, boolean z, boolean z2);

    boolean contains(String str, boolean z, boolean z2, String str2);

    int count(String str, boolean z, boolean z2);

    void dump(String str, boolean z, boolean z2);

    void erase(String str, boolean z, boolean z2, String str2);

    ValueWrapper[] getAll(String str, boolean z, boolean z2);

    boolean getBoolean(String str, boolean z, boolean z2, String str2, boolean z3);

    byte[] getBytes(String str, boolean z, boolean z2, String str2, byte[] bArr);

    byte[] getBytesJustDisk(String str, boolean z, boolean z2, String str2, byte[] bArr);

    double getDouble(String str, boolean z, boolean z2, String str2, double d);

    float getFloat(String str, boolean z, boolean z2, String str2, float f);

    int getInt(String str, boolean z, boolean z2, String str2, int i);

    long getLong(String str, boolean z, boolean z2, String str2, long j);

    String getString(String str, boolean z, boolean z2, String str2, String str3);

    String[] getStringArray(String str, boolean z, boolean z2, String str2, String[] strArr);

    String[] getStringArrayJustDisk(String str, boolean z, boolean z2, String str2, String[] strArr);

    String getStringJustDisk(String str, boolean z, boolean z2, String str2, String str3);

    List<String> getStringSet(String str, boolean z, boolean z2, String str2, List<String> list);

    List<String> getStringSetJustDisk(String str, boolean z, boolean z2, String str2, List<String> list);

    void init(String str, boolean z, boolean z2);

    void storeBoolean(String str, boolean z, boolean z2, String str2, boolean z3);

    void storeBytes(String str, boolean z, boolean z2, String str2, byte[] bArr);

    void storeBytesJustDisk(String str, boolean z, boolean z2, String str2, byte[] bArr);

    void storeDouble(String str, boolean z, boolean z2, String str2, double d);

    void storeFloat(String str, boolean z, boolean z2, String str2, float f);

    void storeInt(String str, boolean z, boolean z2, String str2, int i);

    void storeLong(String str, boolean z, boolean z2, String str2, long j);

    void storeString(String str, boolean z, boolean z2, String str2, String str3);

    void storeStringArray(String str, boolean z, boolean z2, String str2, String[] strArr);

    void storeStringArrayJustDisk(String str, boolean z, boolean z2, String str2, String[] strArr);

    void storeStringJustDisk(String str, boolean z, boolean z2, String str2, String str3);

    void storeStringSet(String str, boolean z, boolean z2, String str2, List<String> list);

    void storeStringSetJustDisk(String str, boolean z, boolean z2, String str2, List<String> list);
}
